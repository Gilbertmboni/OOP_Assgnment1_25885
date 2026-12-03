package com.auca.taxclearance;

import java.time.LocalDate;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.exceptions.UnauthorizedApprovalException;

public class TaxClearance implements Identifiable, Validatable {

    private String clearanceId;
    private RegisteredTaxpayer taxpayer;
    private LocalDate requestDate;
    private LocalDate expiryDate;
    private String status;
    private RevenueOfficer approvedBy;

    public TaxClearance(String clearanceId, RegisteredTaxpayer taxpayer,
            LocalDate requestDate, LocalDate expiryDate,
            String status, RevenueOfficer approvedBy) {

        this.clearanceId = clearanceId;
        this.taxpayer = taxpayer;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.approvedBy = approvedBy;
    }

    public String getClearanceId() {
        return clearanceId;
    }

    public void setClearanceId(String clearanceId) {
        this.clearanceId = clearanceId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public void setTaxpayer(RegisteredTaxpayer taxpayer) {
        this.taxpayer = taxpayer;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public RevenueOfficer getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(RevenueOfficer approvedBy) {
        this.approvedBy = approvedBy;
    }

    public void approve(boolean hasOverdueBalance,
            boolean hasUnresolvedDeclarations)
            throws UnauthorizedApprovalException {

        if (taxpayer == null || !taxpayer.isActive()) {
            throw new UnauthorizedApprovalException("Taxpayer must be active.");
        }

        if (hasOverdueBalance || hasUnresolvedDeclarations) {
            throw new UnauthorizedApprovalException(
                    "Taxpayer has outstanding obligations or unresolved declarations.");
        }

        if (approvedBy == null || !approvedBy.isActive()) {
            throw new UnauthorizedApprovalException(
                    "An active revenue officer must approve clearance.");
        }

        status = "APPROVED";
    }

    @Override
    public String getId() {
        return clearanceId;
    }

    @Override
    public String getDisplayName() {
        return "Tax Clearance " + clearanceId;
    }

    @Override
    public boolean isActive() {
        return "APPROVED".equalsIgnoreCase(status)
                && expiryDate != null
                && !expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public void validate() throws ValidationException {

        if (clearanceId == null || clearanceId.trim().isEmpty()) {
            throw new ValidationException("Clearance ID cannot be empty.");
        }

        if (taxpayer == null) {
            throw new ValidationException("Taxpayer is required.");
        }

        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Request date is invalid.");
        }

        if (expiryDate == null || !expiryDate.isAfter(requestDate)) {
            throw new ValidationException("Expiry date must be after request date.");
        }

        if (status == null || !(status.equalsIgnoreCase("PENDING")
                || status.equalsIgnoreCase("APPROVED")
                || status.equalsIgnoreCase("REJECTED"))) {
            throw new ValidationException("Clearance status is invalid.");
        }

        if ("APPROVED".equalsIgnoreCase(status)
                && (approvedBy == null || !approvedBy.isActive())) {
            throw new ValidationException("An active approving officer is required.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Clearance ID: " + clearanceId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("Request Date: " + requestDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Status: " + status);
        System.out.println("Approved By: "
                + (approvedBy == null ? "Not approved" : approvedBy.getDisplayName()));
    }

    @Override
    public String getSummary() {
        return clearanceId + " | " + taxpayer.getDisplayName()
                + " | Status: " + status;
    }
}