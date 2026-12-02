
package com.loanflow.temporal.activity;

import org.springframework.stereotype.Component;

@Component
public class LoanActivitiesImpl implements LoanActivities {

    @Override
    public String validateLoan(
            String applicantName,
            double loanAmount) {

        System.out.println("Validating loan application...");

        if (applicantName == null || applicantName.isBlank()) {
            throw new IllegalArgumentException(
                    "Applicant name cannot be empty"
            );
        }

        if (loanAmount <= 0) {
            throw new IllegalArgumentException(
                    "Loan amount must be greater than zero"
            );
        }

        System.out.println("Loan validation successful!");

        return "Loan application validated for "
                + applicantName
                + ". Amount: "
                + loanAmount;
    }
}
