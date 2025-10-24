package dao;
import model.Job;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class JobDAOImpl implements JobDAO {
    @Override
    public boolean addJob(Job job) {
        String sql = "INSERT INTO jobs (company_name, position, status, applied_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, job.getCompanyName());
            ps.setString(2, job.getPosition());
            ps.setString(3, job.getStatus());
            ps.setDate(4, job.getAppliedDate());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Add job failed: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean updateJobStatus(int id, String status) {
        String sql = "UPDATE jobs SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Update job failed: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean deleteJob(int id) {
        String sql = "DELETE FROM jobs WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Delete job failed: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Job> getAllJobs() {
        List<Job> list = new ArrayList<>();
        String sql = "SELECT * FROM jobs";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Job job = new Job(
                        rs.getInt("id"),
                        rs.getString("company_name"),
                        rs.getString("position"),
                        rs.getString("status"),
                        rs.getDate("applied_date")
                );
                list.add(job);
            }
        } catch (SQLException e) {
            System.out.println("Get all jobs failed: " + e.getMessage());
        }
        return list;
    }

    @Override
    public int getTotalJobs() {
        String sql = "SELECT COUNT(*) FROM jobs";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Count jobs failed: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public int getCountByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM jobs WHERE status = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Count by status failed: " + e.getMessage());
        }
        return 0;
    }

}
