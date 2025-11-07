package com.example.plsgod.web;

import com.example.plsgod.dto.JobStatusResponse;
import com.example.plsgod.service.JobStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobs")
public class JobsController {

    private final JobStore jobs;

    public JobsController(JobStore jobs) {
        this.jobs = jobs;
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobStatusResponse> status(@PathVariable String id) {
        JobStore.Status st = jobs.statusOf(id);
        if (st == null) return ResponseEntity.notFound().build();
        String msg = jobs.messageOf(id);
        return ResponseEntity.ok(new JobStatusResponse(id, st.name(), msg));
    }
}
