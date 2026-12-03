package com.auca.revenueofficer;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.abstracts.TaxParty;
import com.auca.exceptions.ValidationException;

public class RevenueOfficer extends TaxParty {

    private String staffNumber;
    private String department;
    private String role;
    private LocalDate hireDate;
    private BigDecimal approvalLimit;
    private boolean active;

    public RevenueOfficer(String partyId, String firstName, String lastName,
            String email, String phoneNumber, LocalDate dateOfBirth,
            String staffNumber, String department, String role,
            LocalDate hireDate, BigDecimal approvalLimit, boolean active) {

        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);

        this.staffNumber = staffNumber;
        this.department = department;
        this.role = role;
        this.hireDate = hireDate;
        this.approvalLimit = approvalLimit;
        this.active = active;
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    public void setStaffNumber(String staffNumber) {
        this.staffNumber = staffNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public BigDecimal getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(BigDecimal approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean isActive() {
        return active;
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

        if (getDateOfBirth() == null || getDateOfBirth().isAfter(LocalDate.now())) {
            throw new ValidationException("Date of birth is invalid.");
        }

        if (staffNumber == null || staffNumber.trim().isEmpty()) {
            throw new ValidationException("Staff number cannot be empty.");
        }

        if (department == null || department.trim().isEmpty()) {
            throw new ValidationException("Department cannot be empty.");
        }

        if (role == null || role.trim().isEmpty()) {
            throw new ValidationException("Role cannot be empty.");
        }

        if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Hire date is invalid.");
        }

        if (approvalLimit == null || approvalLimit.signum() < 0
                || approvalLimit.scale() > 2
                || approvalLimit.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Approval limit is invalid.");
        }
    }

    @Override
    public void printDetails() {
        super.printDetails();

        System.out.println("Staff Number: " + staffNumber);
        System.out.println("Department: " + department);
        System.out.println("Role: " + role);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Approval Limit: " + approvalLimit);
        System.out.println("Active: " + active);
    }

    @Override
    public String getSummary() {
        return super.getSummary()
                + " | Staff Number: " + staffNumber
                + " | Role: " + role
                + " | Active: " + active;
    }
}
