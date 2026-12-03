package com.auca.taxpayment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.taxassessment.TaxAssessment;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;

public class TaxPayment implements Identifiable, Validatable {

    private String paymentId;
    private TaxAssessment assessment;
    private String paymentReference;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod;

    public TaxPayment(String paymentId, TaxAssessment assessment,
            String paymentReference, BigDecimal amount,
            LocalDate paymentDate, String paymentMethod) {

        this.paymentId = paymentId;
        this.assessment = assessment;
        this.paymentReference = paymentReference;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public void setAssessment(TaxAssessment assessment) {
        this.assessment = assessment;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String getId() {
        return paymentId;
    }

    @Override
    public String getDisplayName() {
        return "Payment " + paymentId;
    }

    @Override
    public boolean isActive() {
        return assessment != null
                && "CONFIRMED".equalsIgnoreCase(assessment.getStatus());
    }

    @Override
    public void validate() throws ValidationException {

        if (paymentId == null || paymentId.trim().isEmpty()) {
            throw new ValidationException("Payment ID cannot be empty.");
        }

        if (assessment == null) {
            throw new ValidationException("Assessment is required.");
        }

        assessment.validate();

        if (!"CONFIRMED".equalsIgnoreCase(assessment.getStatus())) {
            throw new ValidationException("Payment requires a confirmed assessment.");
        }

        if (paymentReference == null || paymentReference.trim().isEmpty()) {
            throw new ValidationException("Payment reference cannot be empty.");
        }

        if (amount == null || amount.signum() <= 0
                || amount.scale() > 2
                || amount.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                    "Payment amount must be positive, within the maximum amount and have at most 2 decimal places.");
        }

        if (paymentDate == null || paymentDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Payment date is invalid.");
        }

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new ValidationException("Payment method cannot be empty.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Assessment: " + assessment.getAssessmentId());
        System.out.println("Payment Reference: " + paymentReference);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Payment Method: " + paymentMethod);
    }

    @Override
    public String getSummary() {
        return paymentId + " | Reference: " + paymentReference
                + " | Amount: " + amount;
    }
}
