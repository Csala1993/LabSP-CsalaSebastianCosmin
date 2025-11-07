package com.example.plsgod.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class JobStore {
    public enum Status { PENDING, RUNNING, DONE, ERROR }

    private static class JobInfo {
        volatile Status status;
        volatile String message;
        JobInfo(Status s, String m) { status = s; message = m; }
    }

    private final Map<String, JobInfo> jobs = new ConcurrentHashMap<>();

    public void create(String id) { jobs.put(id, new JobInfo(Status.PENDING, null)); }
    public void running(String id) { jobs.computeIfPresent(id, (k,v)->{v.status=Status.RUNNING; return v;}); }
    public void done(String id, String msg) { jobs.computeIfPresent(id, (k,v)->{v.status=Status.DONE; v.message=msg; return v;}); }
    public void error(String id, String msg) { jobs.computeIfPresent(id, (k,v)->{v.status=Status.ERROR; v.message=msg; return v;}); }

    public Status statusOf(String id) { JobInfo i = jobs.get(id); return i==null?null:i.status; }
    public String messageOf(String id) { JobInfo i = jobs.get(id); return i==null?null:i.message; }
}
