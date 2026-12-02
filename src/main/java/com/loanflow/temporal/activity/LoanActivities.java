package com.loanflow.temporal.activity;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface LoanActivities {

    @ActivityMethod
    String validateLoan(String applicantName, double loanAmount);

}
