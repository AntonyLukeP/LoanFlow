
package com.loanflow.temporal.worker;

import com.loanflow.temporal.workflow.LoanWorkflowImpl;
import com.loanflow.temporal.activity.LoanActivitiesImpl;

import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.context.annotation.Configuration;

@Configuration
public class TemporalWorkerConfig {

    private final WorkflowClient workflowClient;
    private final LoanActivitiesImpl loanActivities;

    private WorkerFactory workerFactory;

    public TemporalWorkerConfig(
            WorkflowClient workflowClient,
            LoanActivitiesImpl loanActivities) {

        this.workflowClient = workflowClient;
        this.loanActivities = loanActivities;
    }

    @PostConstruct
    public void startWorker() {

        workerFactory = WorkerFactory.newInstance(workflowClient);

        Worker worker = workerFactory.newWorker("LOAN_TASK_QUEUE");

        worker.registerWorkflowImplementationTypes(
                LoanWorkflowImpl.class
        );

        worker.registerActivitiesImplementations(
                loanActivities
        );

        workerFactory.start();
    }

    @PreDestroy
    public void stopWorker() {

        if (workerFactory != null) {
            workerFactory.shutdown();
        }
    }
}
