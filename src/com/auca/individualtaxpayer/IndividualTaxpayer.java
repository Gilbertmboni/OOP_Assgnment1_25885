package com.auca.individualtaxpayer;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

public class IndividualTaxpayer extends RegisteredTaxpayer {

    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private boolean resident;

    public IndividualTaxpayer(String partyId, String firstName, String lastName,
            String email, String phoneNumber, LocalDate dateOfBirth,
            String tin, LocalDate registrationDate, String taxpayerStatus,
            String district, String sector, String taxOffice,
            String nationalId, String occupation, String businessName,
            LocalDate businessStartDate, BigDecimal annualTurnover,
            boolean resident) {

        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth,
                tin, registrationDate, taxpayerStatus, district, sector, taxOffice);

        this.nationalId = nationalId;
        this.occupation = occupation;
        this.businessName = businessName;
        this.businessStartDate = businessStartDate;
        this.annualTurnover = annualTurnover;
        this.resident = resident;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public LocalDate getBusinessStartDate() {
        return businessStartDate;
    }

    public void setBusinessStartDate(LocalDate businessStartDate) {
        this.businessStartDate = businessStartDate;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    public boolean isResident() {
        return resident;
    }

    public void setResident(boolean resident) {
        this.resident = resident;
    }

    @Override
    public void validate() throws ValidationException {

        if (getPartyId() == null || getPartyId().trim().length() < 4
                || getPartyId().trim().length() > 30) {
            throw new ValidationException("Party ID must contain 4 to 30 characters.");
        }

        if (getFirstName() == null || getFirstName().trim().length() < 2
                || getFirstName().trim().length() > 60) {
            throw new ValidationException("First name must contain 2 to 60 characters.");
        }

        if (getLastName() == null || getLastName().trim().length() < 2
                || getLastName().trim().length() > 60) {
            throw new ValidationException("Last name must contain 2 to 60 characters.");
        }

        if (getEmail() == null || getEmail().length() > 120
                || !getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ValidationException("Enter a valid email address (maximum 120 characters).");
        }

        if (getPhoneNumber() == null
                || !getPhoneNumber().matches("\\+?\\d{10,15}")) {
            throw new ValidationException("Phone must contain 10 to 15 digits, optionally starting with +.");
        }

        if (getDateOfBirth() == null
                || getDateOfBirth().isAfter(LocalDate.now())) {
            throw new ValidationException("Date of birth is invalid.");
        }

        if (getTin() == null || !getTin().matches("\\d{9}")) {
            throw new ValidationException("TIN must contain exactly 9 digits.");
        }

        if (getRegistrationDate() == null
                || getRegistrationDate().isAfter(LocalDate.now())) {
            throw new ValidationException("Registration date is invalid.");
        }

        if (getDateOfBirth() != null && getRegistrationDate() != null
                && !getDateOfBirth().isBefore(getRegistrationDate())) {
            throw new ValidationException("Date of birth must be before registration date.");
        }

        if (getTaxpayerStatus() == null
                || !(getTaxpayerStatus().equalsIgnoreCase("ACTIVE")
                        || getTaxpayerStatus().equalsIgnoreCase("INACTIVE")
                        || getTaxpayerStatus().equalsIgnoreCase("BLOCKED"))) {
            throw new ValidationException("Status must be ACTIVE, INACTIVE or BLOCKED.");
        }

        if (getDistrict() == null || getDistrict().trim().isEmpty()) {
            throw new ValidationException("District cannot be empty.");
        }

        if (getSector() == null || getSector().trim().isEmpty()) {
            throw new ValidationException("Sector cannot be empty.");
        }

        if (getTaxOffice() == null || getTaxOffice().trim().isEmpty()) {
            throw new ValidationException("Tax office cannot be empty.");
        }

        if (nationalId == null || !nationalId.matches("\\d{16}")) {
            throw new ValidationException("National ID must contain exactly 16 digits.");
        }

        if (occupation == null || occupation.trim().isEmpty()) {
            throw new ValidationException("Occupation cannot be empty.");
        }

        if (businessName == null || businessName.trim().isEmpty()) {
            throw new ValidationException("Business name cannot be empty.");
        }

        if (businessStartDate == null
                || businessStartDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Business start date is invalid.");
        }

        if (getRegistrationDate() != null && businessStartDate != null
                && businessStartDate.isAfter(getRegistrationDate())) {
            throw new ValidationException("Business start date cannot be after registration date.");
        }

        if (annualTurnover == null || annualTurnover.signum() < 0
                || annualTurnover.scale() > 2
                || annualTurnover.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException(
                    "Annual turnover must be between 0 and 999999999999.99, with at most 2 decimals.");
        }
    }

    @Override
    public void printDetails() {
        super.printDetails();

        System.out.println("National ID: " + nationalId);
        System.out.println("Occupation: " + occupation);
        System.out.println("Business Name: " + businessName);
        System.out.println("Business Start Date: " + businessStartDate);
        System.out.println("Annual Turnover: " + annualTurnover);
        System.out.println("Resident: " + resident);
    }

    @Override
    public String getSummary() {
        return super.getSummary()
                + " | Individual"
                + " | National ID: " + nationalId;
    }
}
