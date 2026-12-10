package es.daw.academiajdbc.repository;

import es.daw.academiajdbc.dto.EstadisticaProfesorDto;
import es.daw.academiajdbc.exception.AccesoDatosException;
import es.daw.academiajdbc.model.Profesor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProfesorRepositoryJdbc implements ProfesorRepository {

    private final DataSource dataSource;


    @Override
    public Optional<Profesor> findById(Integer id) {
        String sql = "SELECT id, nombre FROM profesor WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar el profesor " + id, e);
        }
    }

    @Override
    public List<Profesor> findAll() {
        String sql = "SELECT id, nombre FROM profesor ORDER BY nombre";
        List<Profesor> profesores = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                profesores.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar los profesores", e);
        }
        return profesores;
    }

    @Override
    public void save(Profesor profesor) {
        String sql = "INSERT INTO profesor (nombre) VALUES (?)";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, profesor.getNombre());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    profesor.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar el profesor", e);
        }
    }

    @Override
    public void update(Profesor profesor) {
        String sql = "UPDATE profesor SET nombre = ? WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, profesor.getNombre());
            ps.setInt(2, profesor.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar el profesor " + profesor.getId(), e);
        }
    }

    /**
     * Solo borra de la tabla profesor.
     * Sus cursos los borra la BD por el ON DELETE CASCADE de schema.sql.
     */
    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM profesor WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar el profesor " + id, e);
        }
    }

    @Override
    public List<EstadisticaProfesorDto> findEstadisticas() {
        // El LEFT JOIN incluye también a los autores sin libros. Para ellos,
        // COUNT(l.id) da 0 (no cuenta los NULL), pero SUM(l.ejemplares) da NULL
        // porque no hay ningún valor que sumar. COALESCE lo sustituye por 0.
        String sql = """
            
                SELECT p.nombre,
                             COUNT(c.id) AS num_cursos,
                             COALESCE(SUM(c.plazas), 0) AS total_plazas
                             FROM profesor p
                             LEFT JOIN curso c ON c.profesor_id = p.id
                             GROUP BY p.id, p.nombre
                             ORDER BY p.nombre
            """;
        List<EstadisticaProfesorDto> estadisticas = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                estadisticas.add(new EstadisticaProfesorDto(
                        rs.getString("nombre"),
                        rs.getInt("num_cursos"),
                        rs.getInt("total_plazas")));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al obtener las estadísticas", e);
        }
        return estadisticas;
    }


    private Profesor mapRow(ResultSet rs) throws SQLException {
        return new Profesor(rs.getInt("id"), rs.getString("nombre"));
    }
}