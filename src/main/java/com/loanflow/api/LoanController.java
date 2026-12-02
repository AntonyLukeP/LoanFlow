package com.loanflow.api;

import com.loanflow.api.dto.LoanRequest;
import com.loanflow.temporal.workflow.LoanWorkflow;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final WorkflowClient workflowClient;

    public LoanController(WorkflowClient workflowClient) {
        this.workflowClient = workflowClient;
    }

    @PostMapping
    public CompletableFuture<String> submitLoan(
            @RequestBody LoanRequest request) {

        String workflowId = "loan-" + UUID.randomUUID();

        LoanWorkflow workflow = workflowClient.newWorkflowStub(
                LoanWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setWorkflowId(workflowId)
                        .setTaskQueue("LOAN_TASK_QUEUE")
                        .build()
        );

        return WorkflowClient.execute(
                () -> workflow.processLoan(
                        request.getApplicantName(),
                        request.getLoanAmount()
                )
        );
    }
}