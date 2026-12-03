package com.auca.taxobligation;

import java.time.LocalDate;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.taxtype.TaxType;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.exceptions.InvalidTaxPeriodException;

public class TaxObligation implements Identifiable, Validatable {

    private String obligationId;
    private RegisteredTaxpayer taxpayer;
    private TaxType taxType;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDate dueDate;

    public TaxObligation(String obligationId, RegisteredTaxpayer taxpayer,
            TaxType taxType, LocalDate periodStart,
            LocalDate periodEnd, LocalDate dueDate) {

        this.obligationId = obligationId;
        this.taxpayer = taxpayer;
        this.taxType = taxType;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.dueDate = dueDate;
    }

    public String getObligationId() {
        return obligationId;
    }

    public void setObligationId(String obligationId) {
        this.obligationId = obligationId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public void setTaxpayer(RegisteredTaxpayer taxpayer) {
        this.taxpayer = taxpayer;
    }

    public TaxType getTaxType() {
        return taxType;
    }

    public void setTaxType(TaxType taxType) {
        this.taxType = taxType;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String getId() {
        return obligationId;
    }

    @Override
    public String getDisplayName() {
        return "Tax obligation " + obligationId;
    }

    @Override
    public boolean isActive() {
        return taxpayer != null && taxpayer.isActive()
                && taxType != null && taxType.isActive();
    }

    @Override
    public void validate() throws ValidationException {

        if (obligationId == null || obligationId.trim().isEmpty()) {
            throw new ValidationException("Obligation ID cannot be empty.");
        }

        if (taxpayer == null || taxType == null) {
            throw new ValidationException("Taxpayer and tax type references are required.");
        }

        taxpayer.validate();
        taxType.validate();

        if (!taxpayer.isActive() || !taxType.isActive()) {
            throw new ValidationException("Taxpayer and tax type must be active.");
        }

        if (periodStart == null || periodEnd == null || dueDate == null) {
            throw new ValidationException("All obligation dates are required.");
        }

        if (periodStart.isAfter(periodEnd)) {
            throw new InvalidTaxPeriodException("Period start cannot be after period end.");
        }

        if (dueDate.isBefore(periodEnd)) {
            throw new InvalidTaxPeriodException("Due date cannot be before period end.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Obligation ID: " + obligationId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("Tax Type: " + taxType.getTaxName());
        System.out.println("Period Start: " + periodStart);
        System.out.println("Period End: " + periodEnd);
        System.out.println("Due Date: " + dueDate);
    }

    @Override
    public String getSummary() {
        return obligationId + " | " + taxpayer.getDisplayName()
                + " | " + taxType.getTaxName()
                + " | Due: " + dueDate;
    }
}
