
package com.auca.penalty;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.taxobligation.TaxObligation;

public class Penalty implements Identifiable, Validatable {

    private String penaltyId;
    private TaxObligation obligation;
    private String penaltyType;
    private BigDecimal baseAmount;
    private BigDecimal penaltyRate;
    private BigDecimal penaltyAmount;

    public Penalty(String penaltyId, TaxObligation obligation,
            String penaltyType, BigDecimal baseAmount,
            BigDecimal penaltyRate, BigDecimal penaltyAmount)
            throws ValidationException {

        this.penaltyId = penaltyId;
        this.obligation = obligation;
        this.penaltyType = penaltyType;
        this.baseAmount = baseAmount;
        this.penaltyRate = penaltyRate;
        this.penaltyAmount = penaltyAmount;

        validate();
    }

    // Getters

    public String getPenaltyId() {
        return penaltyId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public String getPenaltyType() {
        return penaltyType;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public BigDecimal getPenaltyRate() {
        return penaltyRate;
    }

    public BigDecimal getPenaltyAmount() {
        return penaltyAmount;
    }

    // Setters

    public void setPenaltyId(String penaltyId) {
        this.penaltyId = penaltyId;
    }

    public void setObligation(TaxObligation obligation) {
        this.obligation = obligation;
    }

    public void setPenaltyType(String penaltyType) {
        this.penaltyType = penaltyType;
    }

    public void setBaseAmount(BigDecimal baseAmount) {
        this.baseAmount = baseAmount;
    }

    public void setPenaltyRate(BigDecimal penaltyRate) {
        this.penaltyRate = penaltyRate;
    }

    public void setPenaltyAmount(BigDecimal penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    // Calculate penalty amount

    public void calculatePenalty() throws ValidationException {

        if (baseAmount == null || penaltyRate == null) {
            throw new ValidationException(
                    "Base amount and penalty rate are required.");
        }

        if (baseAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(
                    "Base amount cannot be negative.");
        }

        if (penaltyRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(
                    "Penalty rate cannot be negative.");
        }

        penaltyAmount = baseAmount
                .multiply(penaltyRate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    // Interface methods

    @Override
    public String getId() {
        return penaltyId;
    }

    @Override
    public String getDisplayName() {
        return "Penalty " + penaltyId;
    }

    @Override
    public boolean isActive() {
        return penaltyAmount != null
                && penaltyAmount.compareTo(BigDecimal.ZERO) > 0;
    }

    @Override
    public void validate() throws ValidationException {

        if (penaltyId == null || penaltyId.trim().isEmpty()) {
            throw new ValidationException("Penalty ID is required.");
        }

        if (obligation == null) {
            throw new ValidationException(
                    "Tax obligation is required for a penalty.");
        }

        if (penaltyType == null || penaltyType.trim().isEmpty()) {
            throw new ValidationException("Penalty type is required.");
        }

        if (baseAmount == null
                || baseAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(
                    "Base amount must be zero or positive.");
        }

        if (penaltyRate == null
                || penaltyRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(
                    "Penalty rate must be zero or positive.");
        }

        if (penaltyAmount == null
                || penaltyAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(
                    "Penalty amount must be zero or positive.");
        }

        if (baseAmount.scale() > 2
                || penaltyAmount.scale() > 2
                || penaltyRate.scale() > 2) {
            throw new ValidationException(
                    "Penalty amounts and rate cannot have more than two decimal places.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("========== PENALTY DETAILS ==========");
        System.out.println("Penalty ID: " + penaltyId);
        System.out.println("Obligation ID: " + obligation.getId());
        System.out.println("Penalty Type: " + penaltyType);
        System.out.println("Base Amount: " + baseAmount);
        System.out.println("Penalty Rate: " + penaltyRate + "%");
        System.out.println("Penalty Amount: " + penaltyAmount);
        System.out.println("Status: " + (isActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("=====================================");
    }

    @Override
    public String getSummary() {
        return "Penalty ID: " + penaltyId
                + " | Type: " + penaltyType
                + " | Amount: " + penaltyAmount;
    }

    @Override
    public String toString() {
        return getSummary();
    }
}
