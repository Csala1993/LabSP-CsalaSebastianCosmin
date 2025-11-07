package com.example.plsgod.dto;

public class JobStatusResponse {
    private String jobId;
    private String status; // PENDING, RUNNING, DONE, ERROR
    private String message;

    public JobStatusResponse() {}
    public JobStatusResponse(String jobId, String status, String message) {
        this.jobId = jobId; this.status = status; this.message = message;
    }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
