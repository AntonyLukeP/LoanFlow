
package com.loanflow.api;

import io.temporal.api.workflowservice.v1.GetSystemInfoRequest;
import io.temporal.client.WorkflowClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final WorkflowClient workflowClient;

    public HealthController(WorkflowClient workflowClient) {
        this.workflowClient = workflowClient;
    }

    @GetMapping("/api/health")
    public String health() {
        return "LoanFlow is connected to Temporal SDK!";
    }

     @GetMapping("/api/temporal-health")
    public String temporalHealth() {

        workflowClient.getWorkflowServiceStubs()
                .blockingStub()
                .getSystemInfo(
                        GetSystemInfoRequest.newBuilder().build()
                );

        return "Successfully connected to Temporal Server!";
    }
}
