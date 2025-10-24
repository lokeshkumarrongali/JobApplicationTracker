package model;

import java.sql.Date;

public class Job {
    private int id;
    private String companyName;
    private String position;
    private String status;
    private Date appliedDate;

    // For inserting a new job (no id)
    public Job(String companyName, String position, String status, Date appliedDate) {
        this.companyName = companyName;
        this.position = position;
        this.status = status;
        this.appliedDate = appliedDate;
    }

    // For displaying/fetching
    public Job(int id, String companyName, String position, String status, Date appliedDate) {
        this(companyName, position, status, appliedDate);
        this.id = id;
    }

    // Getters and setters...
    public String getCompanyName() {
        return companyName;
    }

    public String getPosition() {
        return position;
    }

    public String getStatus() {
        return status;
    }

    public Date getAppliedDate() {
        return appliedDate;
    }

    public int getId() {
        return  id;
    }
}
