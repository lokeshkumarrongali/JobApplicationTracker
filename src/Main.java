import dao.JobDAO;
import dao.JobDAOImpl;
import model.Job;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        JobDAO dao = new JobDAOImpl();

        while (true) {
            System.out.println("\n===== JOB TRACKER MENU =====");
            System.out.println("1. Add Job Application");
            System.out.println("2. Update Job Status");
            System.out.println("3. Delete Job Application");
            System.out.println("4. View All Jobs");
            System.out.println("5. Exit");
            System.out.println("6. View Analytics");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Company Name: ");
                    String company = sc.nextLine();
                    System.out.print("Position: ");
                    String position = sc.nextLine();
                    System.out.print("Status (Applied/Interviewing/Selected/Rejected): ");
                    String status = sc.nextLine();
                    System.out.print("Applied Date (yyyy-mm-dd): ");
                    String date = sc.nextLine();
                    Job job = new Job(company, position, status, Date.valueOf(date));
                    boolean success = dao.addJob(job);
                    System.out.println(success ? "Job added!" : "Failed to add job.");
                }
                case 2 -> {
                    System.out.print("Job ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("New Status: ");
                    String status = sc.nextLine();
                    boolean success = dao.updateJobStatus(id, status);
                    System.out.println(success ? "Status updated!" : "Failed to update.");
                }
                case 3 -> {
                    System.out.print("Job ID to delete: ");
                    int id = sc.nextInt(); sc.nextLine();
                    boolean success = dao.deleteJob(id);
                    System.out.println(success ? "Deleted!" : "Failed to delete.");
                }
                case 4 -> {
                    List<Job> jobs = dao.getAllJobs();
                    System.out.printf("%-5s %-15s %-15s %-15s %-15s\n", "ID", "Company", "Position", "Status", "Applied Date");
                    for (Job job : jobs) {
                        System.out.printf("%-5d %-15s %-15s %-15s %-15s\n",
                                job.getId(), job.getCompanyName(), job.getPosition(), job.getStatus(), job.getAppliedDate());
                    }
                }
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }

// After your existing case 5
                case 6 -> {
                    System.out.println("Total jobs: " + dao.getTotalJobs());
                    String[] statuses = {"Applied", "Interviewing", "Selected", "Rejected"};
                    for (String s : statuses) {
                        System.out.println(s + ": " + dao.getCountByStatus(s));
                    }
                }

                default -> System.out.println("Invalid choice! Try again.");

            }
        }
    }
}
