
package com.loanflow.temporal.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface LoanWorkflow {

    @WorkflowMethod
    String processLoan(String applicantName, double loanAmount);

}
