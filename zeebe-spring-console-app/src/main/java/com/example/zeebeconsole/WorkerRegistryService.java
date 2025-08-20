package com.example.zeebeconsole;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.worker.JobHandler;
import io.camunda.zeebe.client.api.worker.JobWorker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class WorkerRegistryService {

    @Autowired
    private ZeebeClient zeebeClient;

    private final Map<String, JobWorker> workers = new ConcurrentHashMap<>();

    public void registerWorker(String jobType, JobHandler handler) {
        JobWorker worker = zeebeClient.newWorker()
                .jobType(jobType)
                .handler(handler)
                .open();
        workers.put(jobType, worker);
        System.out.println("Worker registered for jobType: " + jobType);
    }
}
