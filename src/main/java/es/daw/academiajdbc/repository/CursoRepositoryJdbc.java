package es.daw.academiajdbc.repository;

import es.daw.academiajdbc.exception.AccesoDatosException;
import es.daw.academiajdbc.model.Profesor;
import es.daw.academiajdbc.model.Curso;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CursoRepositoryJdbc implements CursoRepository {

    /*
     * SELECT común a todas las consultas.
     * Los alias p_id y p_nombre evitan la ambigüedad con el id del curso.
     */
    private static final String SELECT_BASE = """
            SELECT c.id, c.codigo, c.nombre, c.fecha_inicio, c.plazas,
                   p.id AS p_id, p.nombre AS p_nombre
            FROM curso c
            JOIN profesor p ON c.profesor_id = p.id
            """;

    private final DataSource dataSource;


    @Override
    public Optional<Curso> findById(Integer id) {
        String sql = SELECT_BASE + "WHERE c.id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar el curso " + id, e);
        }
    }

    @Override
    public Optional<Curso> findByCodigo(String codigo) {
        String sql = SELECT_BASE + "WHERE c.codigo = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar el curso con código " + codigo, e);
        }
    }

    @Override
    public List<Curso> findAll() {
        String sql = SELECT_BASE + "ORDER BY c.fecha_inicio DESC, c.nombre";
        List<Curso> cursos = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cursos.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar los cursos", e);
        }
        return cursos;
    }


    @Override
    public void save(Curso curso) {
        String sql = """
                INSERT INTO curso (codigo, nombre, profesor_id, fecha_inicio, plazas)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, curso.getCodigo());
            ps.setString(2, curso.getNombre());
            ps.setInt(3, curso.getProfesor().getId());
            ps.setObject(4, curso.getFechaInicio());   // LocalDate → DATE
            ps.setInt(5, curso.getPlazas());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    curso.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar el curso", e);
        }
    }

    /** El código no se modifica: no aparece en el SET. */
    @Override
    public void update(Curso curso) {
        String sql = """
                UPDATE curso
                SET nombre = ?, profesor_id = ?, fecha_inicio = ?, plazas = ?
                WHERE id = ?
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, curso.getNombre());
            ps.setInt(2, curso.getProfesor().getId());
            ps.setObject(3, curso.getFechaInicio());
            ps.setInt(4, curso.getPlazas());
            ps.setInt(5, curso.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar el curso " + curso.getCodigo(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM curso WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar el curso " + id, e);
        }
    }

    @Override
    public int countByProfesorId(Integer profesorId) {
        String sql = "SELECT COUNT(*) FROM curso WHERE profesor_id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, profesorId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();   // COUNT siempre devuelve una fila
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al contar los cursos del profesor " + profesorId, e);
        }
    }

    private Curso mapRow(ResultSet rs) throws SQLException {
        Profesor profesor = new Profesor(rs.getInt("p_id"), rs.getString("p_nombre"));

        return new Curso(
                rs.getInt("id"),
                rs.getString("codigo"),
                rs.getString("nombre"),
                profesor,
                // getObject con el tipo: convierte DATE directamente a LocalDate
                rs.getObject("fecha_inicio", LocalDate.class),
                rs.getInt("plazas"));
    }
}