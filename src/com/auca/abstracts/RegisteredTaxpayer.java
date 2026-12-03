package com.auca.abstracts;

import java.time.LocalDate;

import com.auca.exceptions.ValidationException;

public abstract class RegisteredTaxpayer extends TaxParty {

    private String tin;
    private LocalDate registrationDate;
    private String taxpayerStatus;
    private String district;
    private String sector;
    private String taxOffice;

    public RegisteredTaxpayer(String partyId, String firstName, String lastName,
            String email, String phoneNumber, LocalDate dateOfBirth,
            String tin, LocalDate registrationDate, String taxpayerStatus,
            String district, String sector, String taxOffice) {

        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);

        this.tin = tin;
        this.registrationDate = registrationDate;
        this.taxpayerStatus = taxpayerStatus;
        this.district = district;
        this.sector = sector;
        this.taxOffice = taxOffice;
    }

    public String getTin() {
        return tin;
    }

    public void setTin(String tin) {
        this.tin = tin;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getTaxpayerStatus() {
        return taxpayerStatus;
    }

    public void setTaxpayerStatus(String taxpayerStatus) {
        this.taxpayerStatus = taxpayerStatus;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public void setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
    }

    @Override
    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(taxpayerStatus);
    }

    @Override
    public abstract void validate() throws ValidationException;

    @Override
    public void printDetails() {
        super.printDetails();

        System.out.println("TIN: " + tin);
        System.out.println("Registration Date: " + registrationDate);
        System.out.println("Taxpayer Status: " + taxpayerStatus);
        System.out.println("District: " + district);
        System.out.println("Sector: " + sector);
        System.out.println("Tax Office: " + taxOffice);
    }

    @Override
    public String getSummary() {
        return super.getSummary()
                + " | TIN: " + tin
                + " | Status: " + taxpayerStatus;
    }
}
