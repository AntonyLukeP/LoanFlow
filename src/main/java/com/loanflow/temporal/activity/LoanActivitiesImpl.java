package com.loanflow.temporal.activity;

import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class LoanActivitiesImpl implements LoanActivities {

    private final AtomicInteger attempts = new AtomicInteger(0);

    @Override
    public String validateLoan(String applicantName, double loanAmount) {

        System.out.println("Calling external credit service...");

        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Activity interrupted", e);
        }

        System.out.println("Credit service responded!");

        return "Loan validated for " + applicantName;
    }
}

