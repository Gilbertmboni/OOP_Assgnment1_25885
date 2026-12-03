package com.auca.taxdeclaration;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import com.auca.taxobligation.TaxObligation;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.exceptions.InvalidTaxCalculationException;

public class TaxDeclaration implements Identifiable, Validatable {

    private String declarationId;
    private TaxObligation obligation;
    private LocalDate filingDate;
    private BigDecimal taxableAmount;
    private BigDecimal declaredTax;
    private String status;

    public TaxDeclaration(String declarationId, TaxObligation obligation,
            LocalDate filingDate, BigDecimal taxableAmount,
            BigDecimal declaredTax, String status) {

        this.declarationId = declarationId;
        this.obligation = obligation;
        this.filingDate = filingDate;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;
        this.status = status;
    }

    public String getDeclarationId() {
        return declarationId;
    }

    public void setDeclarationId(String declarationId) {
        this.declarationId = declarationId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public void setObligation(TaxObligation obligation) {
        this.obligation = obligation;
    }

    public LocalDate getFilingDate() {
        return filingDate;
    }

    public void setFilingDate(LocalDate filingDate) {
        this.filingDate = filingDate;
    }

    public BigDecimal getTaxableAmount() {
        return taxableAmount;
    }

    public void setTaxableAmount(BigDecimal taxableAmount) {
        this.taxableAmount = taxableAmount;
    }

    public BigDecimal getDeclaredTax() {
        return declaredTax;
    }

    public void setDeclaredTax(BigDecimal declaredTax) {
        this.declaredTax = declaredTax;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal calculateExpectedTax() {
        return taxableAmount.multiply(obligation.getTaxType().getRate())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String getId() {
        return declarationId;
    }

    @Override
    public String getDisplayName() {
        return "Declaration " + declarationId;
    }

    @Override
    public boolean isActive() {
        return "FILED".equalsIgnoreCase(status)
                || "LATE".equalsIgnoreCase(status);
    }

    @Override
    public void validate() throws ValidationException {

        if (declarationId == null || declarationId.trim().isEmpty()) {
            throw new ValidationException("Declaration ID cannot be empty.");
        }

        if (obligation == null) {
            throw new ValidationException("An obligation is required.");
        }

        obligation.validate();

        if (filingDate == null || filingDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Filing date is invalid.");
        }

        if (taxableAmount == null || taxableAmount.signum() < 0
                || taxableAmount.scale() > 2
                || taxableAmount.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Taxable amount is invalid.");
        }

        if (declaredTax == null || declaredTax.signum() < 0
                || declaredTax.scale() > 2
                || declaredTax.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Declared tax is invalid.");
        }

        if (status == null || !(status.equalsIgnoreCase("FILED")
                || status.equalsIgnoreCase("LATE")
                || status.equalsIgnoreCase("REJECTED"))) {
            throw new ValidationException("Declaration status is invalid.");
        }

        BigDecimal expected = calculateExpectedTax();

        if (declaredTax.subtract(expected).abs()
                .compareTo(new BigDecimal("0.01")) > 0) {
            throw new InvalidTaxCalculationException(
                    "Declared tax does not match the expected tax of " + expected);
        }

        if (filingDate.isAfter(obligation.getDueDate())
                && !status.equalsIgnoreCase("LATE")) {
            throw new ValidationException("A late declaration must have LATE status.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Declaration ID: " + declarationId);
        System.out.println("Obligation: " + obligation.getObligationId());
        System.out.println("Filing Date: " + filingDate);
        System.out.println("Taxable Amount: " + taxableAmount);
        System.out.println("Declared Tax: " + declaredTax);
        System.out.println("Status: " + status);
        System.out.println("Expected Tax: " + calculateExpectedTax());
    }

    @Override
    public String getSummary() {
        return declarationId + " | Taxable: " + taxableAmount
                + " | Declared Tax: " + declaredTax
                + " | Status: " + status;
    }
}
