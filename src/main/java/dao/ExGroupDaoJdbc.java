package dao;

import model.ExGroup;
import model.Excursion;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExGroupDaoJdbc implements Dao<ExGroup, Integer> {
    @Override
    public Integer create(ExGroup G) {
        if (G == null) throw new IllegalArgumentException("Group can't be null");

        final String sql = "INSERT INTO exgroups (NameCourse, PhaseGroup, StudentsNumber) VALUES (?,?,?)";

        try (Connection con = ConnectionExc.get();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, G.getNameCourse());
            ps.setString(2, G.getPhaseGroup());
            ps.setInt(3, G.getStudentsNumber());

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
    public Optional<ExGroup> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public List<ExGroup> findAll() {
        List<ExGroup> groupsList = new ArrayList<>();
        String sql = "SELECT IdGroup, NameCourse, PhaseGroup, StudentsNumber FROM exgroups";
        try (Connection conn = ConnectionExc.get();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int counter = 1;
            while (rs.next()) {
                ExGroup group = map(rs);
                // Addition of temporary Id to manage each teacher
                group.setTempId(counter++);
                groupsList.add(group);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error listing groups", e);
        }
        return groupsList;
    }

    @Override
    public List<Excursion> findAll(String query) {
        return List.of();
    }

    // Map of the data
    private ExGroup map(ResultSet rs) throws SQLException {
        return new ExGroup(
                rs.getInt("IdGroup"),
                rs.getString("NameCourse"),
                rs.getString("PhaseGroup"),
                rs.getInt("StudentsNumber")
        );
    }

    @Override
    public boolean update(ExGroup group) {
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        String deleteSql = "DELETE FROM exGroups where idGroup=?";
        try (Connection con = ConnectionExc.get()){
            try(PreparedStatement psDelete = con.prepareStatement(deleteSql)){
                psDelete.setInt(1, id);
                return psDelete.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                System.out.println("Cannot delete group: it is associated in excursions data base.");
                return false;
            } else {
                throw new RuntimeException("Error deleting group", e);
            }
        }
    }
}
