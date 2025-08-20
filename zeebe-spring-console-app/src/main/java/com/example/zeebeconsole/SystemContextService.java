package com.example.zeebeconsole;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.client.api.worker.JobHandler;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class SystemContextService implements JobHandler {

    ObjectMapper mapper;

    public SystemContextService() {
        mapper = new ObjectMapper();
    }

    @Override
    public void handle(JobClient client, ActivatedJob job) {
        System.out.println("Handling job: " + job);
        long instanceId = job.getProcessInstanceKey();
        client.newCompleteCommand(job.getKey())
                .variables(Map.of("status", "done"))
                .send()
//              .join();
                .whenComplete((result, ex) -> {
                    if (ex == null) {

                        System.out.printf("Completed job successful [instance=%s] [result=%s]%n", instanceId, job.getKey());
                    } else {
                        System.out.printf("\"Failed to complete job [instance=%s] [error=%s]%n", instanceId, ex.getMessage());
                    }
                });

    }
}
