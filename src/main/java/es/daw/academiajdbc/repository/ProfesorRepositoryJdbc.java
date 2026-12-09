package es.daw.academiajdbc.repository;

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

    private Profesor mapRow(ResultSet rs) throws SQLException {
        return new Profesor(rs.getInt("id"), rs.getString("nombre"));
    }
}