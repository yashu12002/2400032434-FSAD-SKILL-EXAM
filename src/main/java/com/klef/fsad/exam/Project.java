package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity              // Marks this class as a database entity
@Table(name = "project")  // Maps to 'project' table in DB
public class Project {

    @Id                    // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    @Column(name = "project_id")
    private int id;

    @Column(name = "project_name", nullable = false, length = 100)
    private String name;

    @Column(name = "project_description", length = 500)
    private String description;

    @Temporal(TemporalType.DATE)
    @Column(name = "project_date")
    private Date date;

    @Column(name = "project_status", length = 50)
    private String status;

    @Column(name = "project_manager", length = 100)
    private String projectManager;

    @Column(name = "budget")
    private double budget;

    @Column(name = "team_size")
    private int teamSize;

    @Temporal(TemporalType.DATE)
    @Column(name = "deadline")
    private Date deadline;

    // No-arg constructor (REQUIRED by Hibernate)
    public Project() {}

    // Parameterized constructor
    public Project(String name, String description, Date date, String status,
                   String projectManager, double budget, int teamSize, Date deadline) {
        this.name = name; this.description = description; this.date = date;
        this.status = status; this.projectManager = projectManager;
        this.budget = budget; this.teamSize = teamSize; this.deadline = deadline;
    }

    // Getters and Setters (right-click → Source → Generate Getters and Setters)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getProjectManager() { return projectManager; }
    public void setProjectManager(String projectManager) { this.projectManager = projectManager; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public int getTeamSize() { return teamSize; }
    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    @Override
    public String toString() {
        return "\n===== PROJECT =====" +
            "\nID: " + id + "\nName: " + name + "\nDesc: " + description +
            "\nDate: " + date + "\nStatus: " + status +
            "\nManager: " + projectManager + "\nBudget: " + budget +
            "\nTeam: " + teamSize + "\nDeadline: " + deadline;
    }
}

