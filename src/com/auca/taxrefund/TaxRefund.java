package com.auca.taxrefund;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.taxassessment.TaxAssessment;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.exceptions.UnauthorizedApprovalException;

public class TaxRefund implements Identifiable, Validatable {

    private String refundId;
    private RegisteredTaxpayer taxpayer;
    private TaxAssessment assessment;
    private BigDecimal requestedAmount;
    private LocalDate requestDate;
    private String status;

    public TaxRefund(String refundId, RegisteredTaxpayer taxpayer,
            TaxAssessment assessment, BigDecimal requestedAmount,
            LocalDate requestDate, String status) {

        this.refundId = refundId;
        this.taxpayer = taxpayer;
        this.assessment = assessment;
        this.requestedAmount = requestedAmount;
        this.requestDate = requestDate;
        this.status = status;
    }

    public String getRefundId() {
        return refundId;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public void setTaxpayer(RegisteredTaxpayer taxpayer) {
        this.taxpayer = taxpayer;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public void setAssessment(TaxAssessment assessment) {
        this.assessment = assessment;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(BigDecimal requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void approve(BigDecimal verifiedOverpayment, BigDecimal officerLimit)
            throws UnauthorizedApprovalException {

        if (verifiedOverpayment == null || requestedAmount == null
                || requestedAmount.compareTo(BigDecimal.ZERO) <= 0
                || requestedAmount.compareTo(verifiedOverpayment) > 0) {
            throw new UnauthorizedApprovalException(
                    "Refund cannot exceed the verified overpayment.");
        }

        if (officerLimit == null || requestedAmount.compareTo(officerLimit) > 0) {
            throw new UnauthorizedApprovalException(
                    "Officer approval limit is insufficient.");
        }

        status = "APPROVED";
    }

    @Override
    public String getId() {
        return refundId;
    }

    @Override
    public String getDisplayName() {
        return "Refund " + refundId;
    }

    @Override
    public boolean isActive() {
        return "PENDING".equalsIgnoreCase(status);
    }

    @Override
    public void validate() throws ValidationException {

        if (refundId == null || refundId.trim().isEmpty()) {
            throw new ValidationException("Refund ID cannot be empty.");
        }

        if (taxpayer == null || assessment == null) {
            throw new ValidationException("Taxpayer and assessment are required.");
        }

        if (!taxpayer.isActive()) {
            throw new ValidationException("Taxpayer must be active.");
        }

        if (!assessment.isActive()) {
            throw new ValidationException("Assessment must be confirmed.");
        }

        if (requestedAmount == null || requestedAmount.signum() <= 0
                || requestedAmount.scale() > 2) {
            throw new ValidationException("Requested refund amount is invalid.");
        }

        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Refund request date is invalid.");
        }

        if (status == null || !(status.equalsIgnoreCase("PENDING")
                || status.equalsIgnoreCase("APPROVED")
                || status.equalsIgnoreCase("REJECTED"))) {
            throw new ValidationException("Refund status is invalid.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Refund ID: " + refundId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("Assessment: " + assessment.getAssessmentId());
        System.out.println("Requested Amount: " + requestedAmount);
        System.out.println("Request Date: " + requestDate);
        System.out.println("Status: " + status);
    }

    @Override
    public String getSummary() {
        return refundId + " | " + taxpayer.getDisplayName()
                + " | Amount: " + requestedAmount
                + " | Status: " + status;
    }
}
