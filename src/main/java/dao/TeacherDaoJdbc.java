package dao;

import model.Excursion;
import model.Teacher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Needs: Create teacher
public class TeacherDaoJdbc implements Dao<Teacher, Integer> {

    @Override
    public Integer create(Teacher T) {
        if (T == null) throw new IllegalArgumentException("Teacher can't be null");

        final String sql = "INSERT INTO teachers (FirstName, LastName, Telephone, BirthDate) VALUES (?,?,?,?)";

        try (Connection con = ConnectionExc.get();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, T.getFirstName());
            ps.setString(2, T.getLastName());
            ps.setString(3, T.getTelephone());
            ps.setDate(4, T.getBirthDate());

            int rows = ps.executeUpdate();
            if (rows != 1) {
                throw new RuntimeException("The INSERT did not affect exactly 1 row (rows= " + rows + ")");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                } else {
                    throw new RuntimeException();
                }
            }
        } catch (SQLException e) {
            String msg = String.format("Error creating record | SQLState=%s | ErrorCode=%d | Message=%s",
                    e.getSQLState(), e.getErrorCode(), e.getMessage()
            );
            throw new RuntimeException(msg, e);
        }
    }

    @Override
    public Optional<Teacher> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public List<Teacher> findAll() {
        List<Teacher> teachersList = new ArrayList<>();
        String sql = "SELECT IdTeacher, FirstName, LastName, Telephone, BirthDate FROM teachers";
        try (Connection conn = ConnectionExc.get();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int counter = 1;
            while (rs.next()) {
                Teacher teacher = map(rs);
                // Addition of temporary Id to manage each teacher
                teacher.setTempID(counter++);
                teachersList.add(teacher);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error listing teachers", e);
        }
        return teachersList;
    }

    @Override
    public List<Excursion> findAll(String query) {
        return List.of();
    }

    // Map of the data
    private Teacher map(ResultSet rs) throws SQLException {
        return new Teacher(
                rs.getInt("IdTeacher"),
                rs.getString("FirstName"),
                rs.getString("LastName"),
                rs.getString("Telephone"),
                rs.getDate("BirthDate")
        );
    }

    @Override
    public boolean update(Teacher teacher) {
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        return false;
    }

}
