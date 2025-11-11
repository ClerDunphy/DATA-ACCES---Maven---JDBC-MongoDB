package dao;

import model.Excursion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExcursionDaoJdbc implements Dao<Excursion, Integer> {

    public List<Excursion> findByDateRange(Date start, Date end) {
        List<Excursion> excursionsList = new ArrayList<>();
        String sql = "SELECT * FROM excursions WHERE DayDate BETWEEN ? AND ?";
        try (Connection conn = ConnectionExc.get();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int counter = 1;
            while (rs.next()) {
                Excursion excursion = map(rs);
                // Addition of temporary Id to manage each teacher
                excursion.setTempId(counter++);
                excursionsList.add(excursion);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error listing groups", e);
        }
        return excursionsList;
    }

    public Integer create(Excursion E) {
        if (E == null) throw new IllegalArgumentException("Excursion can't be null");

        final String sql = "INSERT INTO excursions (Destination, Duration, DayDate, Amount, IdGroup) VALUES (?,?,?,?,?)";

        try (Connection con = ConnectionExc.get();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, E.getDestination());
            ps.setString(2, E.getDuration());
            ps.setDate(3, E.getDayDate());
            ps.setDouble(4, E.getAmount());
            ps.setInt(5, E.getIdGroup());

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

    public Integer teachersAndExc(int idExc, int idTeach) {
        String sql = "INSERT INTO excteach (IdTeacher, IdExcursion) VALUES (?,?)";
        try (Connection conn = ConnectionExc.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTeach);
            ps.setInt(2, idExc);
            ps.executeUpdate();

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new RuntimeException("No data inserted");
            }

        } catch (SQLException e) {
            String msg = String.format("Error creating record | SQLState=%s | ErrorCode=%d | Message=%s",
                    e.getSQLState(), e.getErrorCode(), e.getMessage());
        }
        return 0;
    }

    @Override
    public Optional<Excursion> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public List<Excursion> findAll() {
        return List.of();
    }

    @Override
    public List<Excursion> findAll(String query) {
        List<Excursion> excursionsList = new ArrayList<>();
        String sql = query;
        try (Connection conn = ConnectionExc.get();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int counter = 1;
            while (rs.next()) {
                Excursion excursion = map(rs);
                // Addition of temporary Id to manage each teacher
                excursion.setTempId(counter++);
                excursionsList.add(excursion);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error listing groups", e);
        }
        return excursionsList;
    }

    private Excursion map(ResultSet rs) throws SQLException {
        return new Excursion(
                rs.getInt("IdExcursion"),
                rs.getString("Destination"),
                rs.getString("Duration"),
                rs.getDate("DayDate"),
                rs.getDouble("Amount"),
                rs.getString("ExStatus"),
                rs.getInt("IdGroup")
        );
    }

    public boolean update(Excursion E) {
        int id = E.getIdExcursion();
        final String sql = "UPDATE excursions SET ExStatus  = 'Finished' WHERE IdExcursion = ?";

        try (Connection con = ConnectionExc.get();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting group", e);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "DELETE FROM excursions where IdExcursion=?";
        try (Connection con = ConnectionExc.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting group", e);
        }
    }

    public boolean changeDate(Date date, int id) {
        String sql = "UPDATE excursions SET DayDate = ? WHERE IdExcursion = ?";

        try (Connection conn = ConnectionExc.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, date);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting group", e);
        }
    }

    public List<String> excursionsAndTeachers() {
        String sql = """
                SELECT
                            e.Destination, e.DayDate,
                            t.FirstName, t.LastName
                        FROM excursions e
                        LEFT JOIN excTeach et ON e.IdExcursion = et.IdExcursion
                        LEFT JOIN teachers t ON et.IdTeacher = t.IdTeacher
                """;
        List<String> excursionsAndTeachersList = null;

        try (Connection conn = ConnectionExc.get();
             PreparedStatement st = conn.prepareStatement(sql)) {
            ResultSet rs = st.executeQuery();

            excursionsAndTeachersList = new ArrayList<>();

            while (rs.next()) {
                String line = String.format(
                        "Excursion %s - %s → %s %s",
                        rs.getString("Destination"),
                        rs.getDate("DayDate").toString(),
                        rs.getString("FirstName"),
                        rs.getString("LastName")
                );
                excursionsAndTeachersList.add(line.trim());
            }

        } catch (SQLException e) {
            System.out.println("Error executing query");
        }
        return excursionsAndTeachersList;
    }
}
