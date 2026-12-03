package com.auca.taxassessment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;

public class TaxAssessment implements Identifiable, Validatable {

    private String assessmentId;
    private TaxDeclaration declaration;
    private BigDecimal assessedTax;
    private BigDecimal adjustmentAmount;
    private LocalDate assessmentDate;
    private String status;

    public TaxAssessment(String assessmentId, TaxDeclaration declaration,
            BigDecimal assessedTax, BigDecimal adjustmentAmount,
            LocalDate assessmentDate, String status) {

        this.assessmentId = assessmentId;
        this.declaration = declaration;
        this.assessedTax = assessedTax;
        this.adjustmentAmount = adjustmentAmount;
        this.assessmentDate = assessmentDate;
        this.status = status;
    }

    public String getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(String assessmentId) {
        this.assessmentId = assessmentId;
    }

    public TaxDeclaration getDeclaration() {
        return declaration;
    }

    public void setDeclaration(TaxDeclaration declaration) {
        this.declaration = declaration;
    }

    public BigDecimal getAssessedTax() {
        return assessedTax;
    }

    public void setAssessedTax(BigDecimal assessedTax) {
        this.assessedTax = assessedTax;
    }

    public BigDecimal getAdjustmentAmount() {
        return adjustmentAmount;
    }

    public void setAdjustmentAmount(BigDecimal adjustmentAmount) {
        this.adjustmentAmount = adjustmentAmount;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        return assessedTax.add(adjustmentAmount);
    }

    @Override
    public String getId() {
        return assessmentId;
    }

    @Override
    public String getDisplayName() {
        return "Assessment " + assessmentId;
    }

    @Override
    public boolean isActive() {
        return "CONFIRMED".equalsIgnoreCase(status);
    }

    @Override
    public void validate() throws ValidationException {

        if (assessmentId == null || assessmentId.trim().isEmpty()) {
            throw new ValidationException("Assessment ID cannot be empty.");
        }

        if (declaration == null) {
            throw new ValidationException("Declaration is required.");
        }

        declaration.validate();

        if ("REJECTED".equalsIgnoreCase(declaration.getStatus())) {
            throw new ValidationException("A rejected declaration cannot be assessed.");
        }

        if (assessedTax == null || assessedTax.signum() < 0
                || assessedTax.scale() > 2) {
            throw new ValidationException("Assessed tax must be non-negative and have at most 2 decimal places.");
        }

        if (adjustmentAmount == null || adjustmentAmount.scale() > 2) {
            throw new ValidationException("Adjustment must have at most 2 decimal places.");
        }

        if (assessmentDate == null || assessmentDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Assessment date is invalid.");
        }

        if (status == null || !(status.equalsIgnoreCase("DRAFT")
                || status.equalsIgnoreCase("CONFIRMED")
                || status.equalsIgnoreCase("CANCELLED"))) {
            throw new ValidationException("Assessment status must be DRAFT, CONFIRMED or CANCELLED.");
        }

        if (getTotalAmount().signum() < 0) {
            throw new ValidationException("Assessment total cannot be negative.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Declaration: " + declaration.getDeclarationId());
        System.out.println("Assessed Tax: " + assessedTax);
        System.out.println("Adjustment: " + adjustmentAmount);
        System.out.println("Total: " + getTotalAmount());
        System.out.println("Assessment Date: " + assessmentDate);
        System.out.println("Status: " + status);
    }

    @Override
    public String getSummary() {
        return assessmentId + " | Total: " + getTotalAmount()
                + " | Status: " + status;
    }
}
