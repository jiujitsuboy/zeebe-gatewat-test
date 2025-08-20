package com.example.zeebeconsole;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.DeploymentEvent;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Scanner;

@SpringBootApplication
public class ZeebeConsoleApp implements CommandLineRunner {

    @Autowired
    private ZeebeClient zeebeClient;

    @Autowired
    private WorkerRegistryService workerRegistryService;

    @Autowired
    private ApplicationContext context;

    public static void main(String[] args) {
        SpringApplication.run(ZeebeConsoleApp.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nSelect:");
            System.out.println("1. Deploy BPMN");
            System.out.println("2. Start Workflow");
            System.out.println("3. Exit");
            String input = scanner.nextLine();
            if (input.equals("1")) {
                System.out.print("Enter path to BPMN file: ");
                String path = scanner.nextLine();
                try {
//                    DeployResourceResponse response = zeebeClient.newDeployResourceCommand()
//                            .addResourceFile(path)
//                            .send().join();
                    DeploymentEvent response = zeebeClient
                            .newDeployResourceCommand()
                            .addResourceFile(path)
                            .send()
                            .join();
                    System.out.println("Deployed: " + response);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (input.equals("2")) {
                System.out.print("Enter BPMN process ID: ");
                String processId = scanner.nextLine();
                try {
                    ProcessInstanceEvent result = zeebeClient.newCreateInstanceCommand()
                            .bpmnProcessId(processId)
                            .latestVersion()
                            .send().join();
                    System.out.println("Started process instance: " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (input.equals("3")) {
                System.exit(0);
            }
        }
    }

    @PostConstruct
    public void registerWorkers() {
        SystemContextService handler = context.getBean(SystemContextService.class);
        workerRegistryService.registerWorker("SystemContext", handler);
    }
}