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

    @Override
    public int checkCreditScore(String applicantName) {
        System.out.println("Checking credit score for " + applicantName);

        // Simulate an external credit service response
        int creditScore = 720;

        System.out.println("Credit score received: " + creditScore);

        return creditScore;
    }

    @Override
    public boolean calculateEligibility(double loanAmount, int creditScore) {
        System.out.println("Calculating loan eligibility...");

        boolean eligible = loanAmount <= 500000 && creditScore >= 650;
        
        System.out.println("Eligibility calculated: " + eligible);

        return eligible;
    }
}

