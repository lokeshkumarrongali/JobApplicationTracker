package dao;
import model.Job;
import java.util.List;

public interface JobDAO {
    boolean addJob(Job job);
    boolean updateJobStatus(int id, String status);
    boolean deleteJob(int id);
    List<Job> getAllJobs();
    int getTotalJobs();
    int getCountByStatus(String status);

}
