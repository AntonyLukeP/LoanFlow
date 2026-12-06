
package com.loanflow.temporal.workflow;

import com.loanflow.temporal.activity.LoanActivities;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class LoanWorkflowImpl implements LoanWorkflow {

    private final LoanActivities activities =
        Workflow.newActivityStub(
                LoanActivities.class,
                ActivityOptions.newBuilder()

                        .setStartToCloseTimeout(Duration.ofSeconds(5))

                        .setRetryOptions(
                                RetryOptions.newBuilder()
                                        .setInitialInterval(Duration.ofSeconds(2))
                                        .setBackoffCoefficient(2.0)
                                        .setMaximumInterval(Duration.ofSeconds(10))
                                        .setMaximumAttempts(3)
                                        .build()
                        )

                        .build()
        );
    
    @Override
    public String processLoan(
            String applicantName,
            double loanAmount) {

        return activities.validateLoan(
                applicantName,
                loanAmount
        );
    }
}
