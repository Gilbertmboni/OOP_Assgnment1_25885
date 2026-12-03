package com.auca.corporatetaxpayer;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

public class CorporateTaxpayer extends RegisteredTaxpayer {

    private String companyRegistrationNo;
    private String legalName;
    private LocalDate incorporationDate;
    private String businessSector;
    private String authorizedRepresentative;
    private BigDecimal annualTurnover;

    public CorporateTaxpayer(String partyId, String firstName, String lastName,
            String email, String phoneNumber, LocalDate dateOfBirth,
            String tin, LocalDate registrationDate, String taxpayerStatus,
            String district, String sector, String taxOffice,
            String companyRegistrationNo, String legalName,
            LocalDate incorporationDate, String businessSector,
            String authorizedRepresentative, BigDecimal annualTurnover) {

        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth,
                tin, registrationDate, taxpayerStatus, district, sector, taxOffice);

        this.companyRegistrationNo = companyRegistrationNo;
        this.legalName = legalName;
        this.incorporationDate = incorporationDate;
        this.businessSector = businessSector;
        this.authorizedRepresentative = authorizedRepresentative;
        this.annualTurnover = annualTurnover;
    }

    public String getCompanyRegistrationNo() {
        return companyRegistrationNo;
    }

    public void setCompanyRegistrationNo(String companyRegistrationNo) {
        this.companyRegistrationNo = companyRegistrationNo;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public LocalDate getIncorporationDate() {
        return incorporationDate;
    }

    public void setIncorporationDate(LocalDate incorporationDate) {
        this.incorporationDate = incorporationDate;
    }

    public String getBusinessSector() {
        return businessSector;
    }

    public void setBusinessSector(String businessSector) {
        this.businessSector = businessSector;
    }

    public String getAuthorizedRepresentative() {
        return authorizedRepresentative;
    }

    public void setAuthorizedRepresentative(String authorizedRepresentative) {
        this.authorizedRepresentative = authorizedRepresentative;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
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
            throw new ValidationException("Enter a valid email address.");
        }

        if (getPhoneNumber() == null
                || !getPhoneNumber().matches("\\+?\\d{10,15}")) {
            throw new ValidationException("Phone number must contain 10 to 15 digits.");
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
            throw new ValidationException("Invalid taxpayer status.");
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

        if (companyRegistrationNo == null
                || !companyRegistrationNo.matches("[A-Z0-9-]{5,30}")) {
            throw new ValidationException(
                    "Company registration number must contain 5 to 30 uppercase letters, digits or hyphens.");
        }

        if (legalName == null || legalName.trim().length() < 3
                || legalName.trim().length() > 120) {
            throw new ValidationException("Legal name must contain 3 to 120 characters.");
        }

        if (incorporationDate == null
                || incorporationDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Incorporation date is invalid.");
        }

        if (getRegistrationDate() != null && incorporationDate != null
                && !incorporationDate.isBefore(getRegistrationDate())) {
            throw new ValidationException("Incorporation date must be before registration date.");
        }

        if (businessSector == null || businessSector.trim().isEmpty()) {
            throw new ValidationException("Business sector cannot be empty.");
        }

        if (authorizedRepresentative == null
                || authorizedRepresentative.trim().isEmpty()) {
            throw new ValidationException("Authorized representative cannot be empty.");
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

        System.out.println("Company Registration Number: " + companyRegistrationNo);
        System.out.println("Legal Name: " + legalName);
        System.out.println("Incorporation Date: " + incorporationDate);
        System.out.println("Business Sector: " + businessSector);
        System.out.println("Authorized Representative: " + authorizedRepresentative);
        System.out.println("Annual Turnover: " + annualTurnover);
    }

    @Override
    public String getDisplayName() {
        return legalName;
    }

    @Override
    public String getSummary() {
        return super.getSummary()
                + " | Corporate: " + legalName
                + " | Company Number: " + companyRegistrationNo;
    }
}
