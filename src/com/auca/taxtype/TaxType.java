package com.auca.taxtype;

import java.math.BigDecimal;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;

public class TaxType implements Identifiable, Validatable {

    private String taxTypeId;
    private String taxCode;
    private String taxName;
    private BigDecimal rate;
    private String filingFrequency;
    private boolean active;

    public TaxType(String taxTypeId, String taxCode, String taxName,
            BigDecimal rate, String filingFrequency, boolean active) {

        this.taxTypeId = taxTypeId;
        this.taxCode = taxCode;
        this.taxName = taxName;
        this.rate = rate;
        this.filingFrequency = filingFrequency;
        this.active = active;
    }

    public String getTaxTypeId() {
        return taxTypeId;
    }

    public void setTaxTypeId(String taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getTaxName() {
        return taxName;
    }

    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public String getFilingFrequency() {
        return filingFrequency;
    }

    public void setFilingFrequency(String filingFrequency) {
        this.filingFrequency = filingFrequency;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getId() {
        return taxTypeId;
    }

    @Override
    public String getDisplayName() {
        return taxName;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void validate() throws ValidationException {

        if (taxTypeId == null || taxTypeId.trim().isEmpty()) {
            throw new ValidationException("Tax type ID cannot be empty.");
        }

        if (taxCode == null || taxCode.trim().isEmpty()) {
            throw new ValidationException("Tax code cannot be empty.");
        }

        if (taxName == null || taxName.trim().isEmpty()) {
            throw new ValidationException("Tax name cannot be empty.");
        }

        if (rate == null || rate.compareTo(BigDecimal.ZERO) < 0
                || rate.compareTo(new BigDecimal("100")) > 0
                || rate.scale() > 2) {
            throw new ValidationException("Tax rate must be between 0 and 100, with at most 2 decimal places.");
        }

        if (filingFrequency == null
                || !(filingFrequency.equalsIgnoreCase("MONTHLY")
                        || filingFrequency.equalsIgnoreCase("QUARTERLY")
                        || filingFrequency.equalsIgnoreCase("ANNUAL"))) {
            throw new ValidationException("Filing frequency must be MONTHLY, QUARTERLY or ANNUAL.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Tax Type ID: " + taxTypeId);
        System.out.println("Tax Code: " + taxCode);
        System.out.println("Tax Name: " + taxName);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Filing Frequency: " + filingFrequency);
        System.out.println("Active: " + active);
    }

    @Override
    public String getSummary() {
        return taxTypeId + " | " + taxCode + " | " + taxName
                + " | Rate: " + rate + "%";
    }
}
