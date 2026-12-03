package com.auca.main;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.auca.abstracts.TaxParty;
import com.auca.abstracts.RegisteredTaxpayer;

import com.auca.interfaces.Identifiable;

import com.auca.individualtaxpayer.IndividualTaxpayer;
import com.auca.corporatetaxpayer.CorporateTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxtype.TaxType;
import com.auca.taxobligation.TaxObligation;
import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.taxassessment.TaxAssessment;
import com.auca.taxpayment.TaxPayment;
import com.auca.penalty.Penalty;
import com.auca.taxrefund.TaxRefund;
import com.auca.taxclearance.TaxClearance;

import com.auca.exceptions.*;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    // Fixed-size arrays
    private static IndividualTaxpayer[] individuals = new IndividualTaxpayer[100];
    private static CorporateTaxpayer[] companies = new CorporateTaxpayer[100];
    private static RevenueOfficer[] officers = new RevenueOfficer[100];
    private static TaxType[] taxTypes = new TaxType[100];
    private static TaxObligation[] obligations = new TaxObligation[200];
    private static TaxDeclaration[] declarations = new TaxDeclaration[200];
    private static TaxAssessment[] assessments = new TaxAssessment[200];
    private static TaxPayment[] payments = new TaxPayment[300];
    private static Penalty[] penalties = new Penalty[200];
    private static TaxRefund[] refunds = new TaxRefund[100];
    private static TaxClearance[] clearances = new TaxClearance[100];

    // Array counters
    private static int individualCount;
    private static int companyCount;
    private static int officerCount;
    private static int taxTypeCount;
    private static int obligationCount;
    private static int declarationCount;
    private static int assessmentCount;
    private static int paymentCount;
    private static int penaltyCount;
    private static int refundCount;
    private static int clearanceCount;

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();
            choice = readInteger("Select option: ");

            try {
                switch (choice) {

                    case 1:
                        registerIndividual();
                        break;

                    case 2:
                        registerCompany();
                        break;

                    case 3:
                        registerOfficer();
                        break;

                    case 4:
                        registerTaxType();
                        break;

                    case 5:
                        createObligation();
                        break;

                    case 6:
                        fileDeclaration();
                        break;

                    case 7:
                        assessDeclaration();
                        break;

                    case 8:
                        confirmAssessment();
                        break;

                    case 9:
                        viewAllRecords();
                        break;

                    case 10:
                        viewDeclarationHistory();
                        break;

                    case 11:
                        viewAssessmentHistory();
                        break;

                    case 12:
                        recordPayment();
                        break;

                    case 13:
                        recordPenalty();
                        break;

                    case 14:
                        requestRefund();
                        break;

                    case 15:
                        requestClearance();
                        break;

                    case 16:
                        searchRecord();
                        break;

                    case 17:
                        updateRecord();
                        break;

                    case 18:
                        viewTaxpayerStatement();
                        break;

                    case 19:
                        viewOutstandingBalances();
                        break;

                    case 20:
                        viewTaxReports();
                        break;

                    case 21:
                        demonstratePolymorphism();
                        break;

                    case 0:
                        System.out.println("Thank you for using TAMS.");
                        break;

                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (ValidationException
                    | DuplicateRecordException
                    | RecordNotFoundException
                    | OverpaymentException
                    | UnauthorizedApprovalException
                    | InvalidStatusTransitionException e) {

                System.out.println("Operation failed: " + e.getMessage());
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n========== TAX ADMINISTRATION MANAGEMENT ==========");
        System.out.println("1. Register Individual Taxpayer");
        System.out.println("2. Register Corporate Taxpayer");
        System.out.println("3. Register Revenue Officer");
        System.out.println("4. Register Tax Type");
        System.out.println("5. Create Tax Obligation");
        System.out.println("6. File Tax Declaration");
        System.out.println("7. Assess Declaration");
        System.out.println("8. Confirm Assessment");
        System.out.println("9. View All Records");
        System.out.println("10. View Declaration History");
        System.out.println("11. View Assessment History");
        System.out.println("12. Record Tax Payment");
        System.out.println("13. Calculate / Record Penalty");
        System.out.println("14. Request / Approve Refund");
        System.out.println("15. Request / Issue Tax Clearance");
        System.out.println("16. Search Record by ID / TIN");
        System.out.println("17. Update Eligible Record");
        System.out.println("18. View Taxpayer Statement");
        System.out.println("19. View Outstanding Balances");
        System.out.println("20. View Tax Reports");
        System.out.println("21. Demonstrate Polymorphism");
        System.out.println("0. Exit");
        System.out.println("====================================================");
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readInteger(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static BigDecimal readMoney(String message) {
        while (true) {
            try {
                return new BigDecimal(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid monetary amount.");
            }
        }
    }

    private static LocalDate readDate(String message) {
        while (true) {
            try {
                return LocalDate.parse(readText(message));
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Use the date format YYYY-MM-DD.");
            }
        }
    }

    private static boolean readYesNo(String message) {
        while (true) {
            String answer = readText(message);

            if (answer.equalsIgnoreCase("YES")) {
                return true;
            }

            if (answer.equalsIgnoreCase("NO")) {
                return false;
            }

            System.out.println("Enter YES or NO.");
        }
    }

    // 1. Register Individual Taxpayer
    private static void registerIndividual() throws ValidationException,
            DuplicateRecordException {

        if (individualCount >= individuals.length) {
            System.out.println("Individual taxpayer storage is full.");
            return;
        }

        System.out.println("\nREGISTER INDIVIDUAL TAXPAYER");

        String partyId = readText("Party ID: ");
        String firstName = readText("First name: ");
        String lastName = readText("Last name: ");
        String email = readText("Email: ");
        String phone = readText("Phone number: ");
        LocalDate birthDate = readDate("Date of birth: ");

        String tin = readText("TIN: ");
        LocalDate registrationDate = readDate("Registration date: ");
        String status = readText("Status (ACTIVE/INACTIVE/BLOCKED): ");
        String district = readText("District: ");
        String sector = readText("Sector: ");
        String taxOffice = readText("Tax office: ");

        String nationalId = readText("National ID: ");
        String occupation = readText("Occupation: ");
        String businessName = readText("Business name: ");
        LocalDate startDate = readDate("Business start date: ");
        BigDecimal turnover = readMoney("Annual turnover: ");
        boolean resident = readYesNo("Resident? YES/NO: ");

        IndividualTaxpayer taxpayer = new IndividualTaxpayer(
                partyId, firstName, lastName, email, phone, birthDate,
                tin, registrationDate, status, district, sector, taxOffice,
                nationalId, occupation, businessName, startDate,
                turnover, resident);

        taxpayer.validate();

        checkDuplicateTaxpayer(partyId, tin, nationalId, null);

        System.out.println("\nREVIEW TAXPAYER");
        taxpayer.printDetails();

        if (readYesNo("Save this taxpayer? YES/NO: ")) {
            individuals[individualCount++] = taxpayer;
            System.out.println("Individual taxpayer registered successfully.");
        } else {
            System.out.println("Registration cancelled. No record saved.");
        }
    }

    // 2. Register Corporate Taxpayer
    private static void registerCompany() throws ValidationException,
            DuplicateRecordException {

        if (companyCount >= companies.length) {
            System.out.println("Corporate taxpayer storage is full.");
            return;
        }

        System.out.println("\nREGISTER CORPORATE TAXPAYER");

        String partyId = readText("Party ID: ");
        String firstName = readText("Representative first name: ");
        String lastName = readText("Representative last name: ");
        String email = readText("Email: ");
        String phone = readText("Phone number: ");
        LocalDate birthDate = readDate("Representative date of birth: ");

        String tin = readText("TIN: ");
        LocalDate registrationDate = readDate("Registration date: ");
        String status = readText("Status: ");
        String district = readText("District: ");
        String sector = readText("Sector: ");
        String taxOffice = readText("Tax office: ");

        String companyNumber = readText("Company registration number: ");
        String legalName = readText("Legal name: ");
        LocalDate incorporationDate = readDate("Incorporation date: ");
        String businessSector = readText("Business sector: ");
        String representative = readText("Authorized representative: ");
        BigDecimal turnover = readMoney("Annual turnover: ");

        CorporateTaxpayer company = new CorporateTaxpayer(
                partyId, firstName, lastName, email, phone, birthDate,
                tin, registrationDate, status, district, sector, taxOffice,
                companyNumber, legalName, incorporationDate, businessSector,
                representative, turnover);

        company.validate();

        checkDuplicateTaxpayer(partyId, tin, null, companyNumber);

        System.out.println("\nREVIEW CORPORATE TAXPAYER");
        company.printDetails();

        if (readYesNo("Save this company? YES/NO: ")) {
            companies[companyCount++] = company;
            System.out.println("Corporate taxpayer registered successfully.");
        } else {
            System.out.println("Registration cancelled.");
        }
    }

    // 3. Register Revenue Officer
    private static void registerOfficer() throws ValidationException,
            DuplicateRecordException {

        if (officerCount >= officers.length) {
            System.out.println("Officer storage is full.");
            return;
        }

        String partyId = readText("Party ID: ");
        String firstName = readText("First name: ");
        String lastName = readText("Last name: ");
        String email = readText("Email: ");
        String phone = readText("Phone number: ");
        LocalDate birthDate = readDate("Date of birth: ");

        String staffNumber = readText("Staff number: ");
        String department = readText("Department: ");
        String role = readText("Role: ");
        LocalDate hireDate = readDate("Hire date: ");
        BigDecimal approvalLimit = readMoney("Approval limit: ");
        boolean active = readYesNo("Active? YES/NO: ");

        for (int i = 0; i < officerCount; i++) {
            if (officers[i].getStaffNumber().equalsIgnoreCase(staffNumber)
                    || officers[i].getPartyId().equalsIgnoreCase(partyId)) {
                throw new DuplicateRecordException("Duplicate officer ID or staff number.");
            }
        }

        RevenueOfficer officer = new RevenueOfficer(
                partyId, firstName, lastName, email, phone, birthDate,
                staffNumber, department, role, hireDate, approvalLimit, active);

        officer.validate();
        officer.printDetails();

        if (readYesNo("Save officer? YES/NO: ")) {
            officers[officerCount++] = officer;
            System.out.println("Officer registered.");
        } else {
            System.out.println("Registration cancelled.");
        }
    }

    // 4. Register Tax Type
    private static void registerTaxType() throws ValidationException,
            DuplicateRecordException {

        if (taxTypeCount >= taxTypes.length) {
            System.out.println("Tax type storage is full.");
            return;
        }

        String id = readText("Tax type ID: ");
        String code = readText("Tax code: ");
        String name = readText("Tax name: ");
        BigDecimal rate = readMoney("Tax rate (%): ");
        String frequency = readText("Filing frequency (MONTHLY/QUARTERLY/ANNUAL): ");
        boolean active = readYesNo("Active? YES/NO: ");

        for (int i = 0; i < taxTypeCount; i++) {
            if (taxTypes[i].getId().equalsIgnoreCase(id)
                    || taxTypes[i].getTaxCode().equalsIgnoreCase(code)) {
                throw new DuplicateRecordException("Tax type ID or code already exists.");
            }
        }

        TaxType type = new TaxType(id, code, name, rate, frequency, active);
        type.validate();
        type.printDetails();

        if (readYesNo("Save tax type? YES/NO: ")) {
            taxTypes[taxTypeCount++] = type;
            System.out.println("Tax type registered.");
        } else {
            System.out.println("Registration cancelled.");
        }
    }

    // 5. Create Tax Obligation
    private static void createObligation() throws ValidationException,
            RecordNotFoundException, DuplicateRecordException,
            InvalidTaxPeriodException {

        if (obligationCount >= obligations.length) {
            System.out.println("Obligation storage is full.");
            return;
        }

        String id = readText("Obligation ID: ");
        String tin = readText("Taxpayer TIN: ");
        String taxTypeId = readText("Tax type ID: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);
        TaxType type = findTaxType(taxTypeId);

        if (taxpayer == null || type == null) {
            throw new RecordNotFoundException("Taxpayer or tax type was not found.");
        }

        LocalDate start = readDate("Period start: ");
        LocalDate end = readDate("Period end: ");
        LocalDate due = readDate("Due date: ");

        for (int i = 0; i < obligationCount; i++) {
            TaxObligation old = obligations[i];

            if (old.getTaxpayer().getTin().equals(tin)
                    && old.getTaxType().getId().equals(taxTypeId)
                    && !start.isAfter(old.getPeriodEnd())
                    && !end.isBefore(old.getPeriodStart())) {
                throw new InvalidTaxPeriodException("Overlapping obligation exists.");
            }
        }

        TaxObligation obligation = new TaxObligation(
                id, taxpayer, type, start, end, due);

        obligation.validate();

        if (readYesNo("Save obligation? YES/NO: ")) {
            obligations[obligationCount++] = obligation;
            System.out.println("Obligation created.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 6. File Tax Declaration
    private static void fileDeclaration() throws ValidationException,
            RecordNotFoundException, DuplicateRecordException,
            InvalidTaxCalculationException {

        if (declarationCount >= declarations.length) {
            System.out.println("Declaration storage is full.");
            return;
        }

        String id = readText("Declaration ID: ");
        String obligationId = readText("Obligation ID: ");

        TaxObligation obligation = findObligation(obligationId);

        if (obligation == null) {
            throw new RecordNotFoundException("Obligation not found.");
        }

        for (int i = 0; i < declarationCount; i++) {
            if (declarations[i].getObligation().getId().equals(obligationId)
                    && declarations[i].isActive()) {
                throw new DuplicateRecordException(
                        "An active declaration already exists for this obligation.");
            }
        }

        LocalDate filingDate = readDate("Filing date: ");
        BigDecimal taxable = readMoney("Taxable amount: ");

        BigDecimal expected = taxable.multiply(obligation.getTaxType().getRate())
                .divide(new BigDecimal("100"), 2,
                        java.math.RoundingMode.HALF_UP);

        System.out.println("Expected tax: " + expected);

        BigDecimal declared = readMoney("Declared tax: ");

        String status = filingDate.isAfter(obligation.getDueDate())
                ? "LATE"
                : "FILED";

        TaxDeclaration declaration = new TaxDeclaration(
                id, obligation, filingDate, taxable, declared, status);

        declaration.validate();

        if (readYesNo("Save declaration? YES/NO: ")) {
            declarations[declarationCount++] = declaration;
            System.out.println("Declaration saved with status " + status);
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 7. Assess Declaration
    private static void assessDeclaration() throws ValidationException,
            RecordNotFoundException, DuplicateRecordException {

        if (assessmentCount >= assessments.length) {
            System.out.println("Assessment storage is full.");
            return;
        }

        String id = readText("Assessment ID: ");
        String declarationId = readText("Declaration ID: ");

        TaxDeclaration declaration = findDeclaration(declarationId);

        if (declaration == null) {
            throw new RecordNotFoundException("Declaration not found.");
        }

        for (int i = 0; i < assessmentCount; i++) {
            if (assessments[i].getDeclaration().getId().equals(declarationId)) {
                throw new DuplicateRecordException("Assessment already exists.");
            }
        }

        if ("REJECTED".equalsIgnoreCase(declaration.getStatus())) {
            throw new ValidationException("Rejected declarations cannot be assessed.");
        }

        BigDecimal assessedTax = declaration.calculateExpectedTax();
        BigDecimal adjustment = readMoney("Adjustment amount (use 0 if none): ");

        TaxAssessment assessment = new TaxAssessment(
                id, declaration, assessedTax, adjustment,
                LocalDate.now(), "DRAFT");

        assessment.validate();
        assessment.printDetails();

        if (readYesNo("Save assessment? YES/NO: ")) {
            assessments[assessmentCount++] = assessment;
            System.out.println("Assessment saved as DRAFT.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 8. Confirm Assessment
    private static void confirmAssessment() throws RecordNotFoundException,
            InvalidStatusTransitionException {

        String id = readText("Assessment ID: ");
        TaxAssessment assessment = findAssessment(id);

        if (assessment == null) {
            throw new RecordNotFoundException("Assessment not found.");
        }

        if (!"DRAFT".equalsIgnoreCase(assessment.getStatus())) {
            throw new InvalidStatusTransitionException(
                    "Only a DRAFT assessment can be confirmed.");
        }

        if (readYesNo("Confirm this assessment? YES/NO: ")) {
            assessment.setStatus("CONFIRMED");
            System.out.println("Assessment confirmed.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 9. View All Records
    private static void viewAllRecords() {

        System.out.println("\n--- INDIVIDUAL TAXPAYERS ---");
        for (int i = 0; i < individualCount; i++) {
            System.out.println(individuals[i].getSummary());
        }

        System.out.println("\n--- CORPORATE TAXPAYERS ---");
        for (int i = 0; i < companyCount; i++) {
            System.out.println(companies[i].getSummary());
        }

        System.out.println("\n--- REVENUE OFFICERS ---");
        for (int i = 0; i < officerCount; i++) {
            System.out.println(officers[i].getSummary());
        }

        System.out.println("\n--- TAX TYPES ---");
        for (int i = 0; i < taxTypeCount; i++) {
            System.out.println(taxTypes[i].getSummary());
        }

        System.out.println("\n--- OBLIGATIONS ---");
        for (int i = 0; i < obligationCount; i++) {
            System.out.println(obligations[i].getSummary());
        }

        System.out.println("\n--- DECLARATIONS ---");
        for (int i = 0; i < declarationCount; i++) {
            System.out.println(declarations[i].getSummary());
        }

        System.out.println("\n--- ASSESSMENTS ---");
        for (int i = 0; i < assessmentCount; i++) {
            System.out.println(assessments[i].getSummary());
        }

        System.out.println("\n--- PAYMENTS ---");
        for (int i = 0; i < paymentCount; i++) {
            System.out.println(payments[i].getSummary());
        }

        System.out.println("\n--- PENALTIES ---");
        for (int i = 0; i < penaltyCount; i++) {
            System.out.println(penalties[i].getSummary());
        }

        System.out.println("\n--- REFUNDS ---");
        for (int i = 0; i < refundCount; i++) {
            System.out.println(refunds[i].getSummary());
        }

        System.out.println("\n--- CLEARANCES ---");
        for (int i = 0; i < clearanceCount; i++) {
            System.out.println(clearances[i].getSummary());
        }
    }

    // 10. View Declaration History
    private static void viewDeclarationHistory() {
        for (int i = 0; i < declarationCount; i++) {
            declarations[i].printDetails();
            System.out.println("---------------------------");
        }
    }

    // 11. View Assessment History
    private static void viewAssessmentHistory() {
        for (int i = 0; i < assessmentCount; i++) {
            assessments[i].printDetails();
            System.out.println("---------------------------");
        }
    }

    // 12. Record Tax Payment
    private static void recordPayment() throws ValidationException,
            RecordNotFoundException, DuplicateRecordException,
            OverpaymentException {

        if (paymentCount >= payments.length) {
            System.out.println("Payment storage is full.");
            return;
        }

        String id = readText("Payment ID: ");
        String assessmentId = readText("Assessment ID: ");
        String reference = readText("Payment reference: ");

        TaxAssessment assessment = findAssessment(assessmentId);

        if (assessment == null) {
            throw new RecordNotFoundException("Assessment not found.");
        }

        if (!assessment.isActive()) {
            throw new ValidationException("Assessment must be confirmed.");
        }

        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].getPaymentReference().equalsIgnoreCase(reference)) {
                throw new DuplicateRecordException("Payment reference already exists.");
            }
        }

        BigDecimal amount = readMoney("Payment amount: ");

        BigDecimal outstanding = getOutstandingBalance(assessment);

        if (amount.compareTo(outstanding) > 0) {
            throw new OverpaymentException("Payment exceeds outstanding balance of " + outstanding);
        }

        String method = readText("Payment method: ");
        LocalDate date = readDate("Payment date: ");

        TaxPayment payment = new TaxPayment(
                id, assessment, reference, amount, date, method);

        payment.validate();

        if (readYesNo("Save payment? YES/NO: ")) {
            payments[paymentCount++] = payment;
            System.out.println("Payment recorded.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 13. Calculate / Record Penalty
    private static void recordPenalty() throws ValidationException,
            RecordNotFoundException, DuplicateRecordException {

        if (penaltyCount >= penalties.length) {
            System.out.println("Penalty storage is full.");
            return;
        }

        String id = readText("Penalty ID: ");
        String obligationId = readText("Obligation ID: ");

        TaxObligation obligation = findObligation(obligationId);

        if (obligation == null) {
            throw new RecordNotFoundException("Obligation not found.");
        }

        for (int i = 0; i < penaltyCount; i++) {
            if (penalties[i].getObligation().getId().equals(obligationId)
                    && penalties[i].getPenaltyType().equalsIgnoreCase("LATE_FILING")) {
                throw new DuplicateRecordException("Late-filing penalty already exists.");
            }
        }

        BigDecimal base = readMoney("Penalty base amount: ");
        BigDecimal rate = new BigDecimal("5");

        Penalty penalty = new Penalty(
                id, obligation, "LATE_FILING", base, rate, BigDecimal.ZERO);

        penalty.calculatePenalty();
        penalty.validate();
        penalty.printDetails();

        if (readYesNo("Save penalty? YES/NO: ")) {
            penalties[penaltyCount++] = penalty;
            System.out.println("Penalty recorded.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 14. Request / Approve Refund
    private static void requestRefund() throws ValidationException,
            RecordNotFoundException, UnauthorizedApprovalException {

        if (refundCount >= refunds.length) {
            System.out.println("Refund storage is full.");
            return;
        }

        String id = readText("Refund ID: ");
        String tin = readText("Taxpayer TIN: ");
        String assessmentId = readText("Assessment ID: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);
        TaxAssessment assessment = findAssessment(assessmentId);

        if (taxpayer == null || assessment == null) {
            throw new RecordNotFoundException("Taxpayer or assessment not found.");
        }

        BigDecimal overpayment = getOverpayment(assessment);

        if (overpayment.signum() <= 0) {
            throw new UnauthorizedApprovalException("There is no verified overpayment.");
        }

        BigDecimal requested = readMoney("Requested refund amount: ");

        TaxRefund refund = new TaxRefund(
                id, taxpayer, assessment, requested,
                LocalDate.now(), "PENDING");

        refund.validate();

        if (requested.compareTo(overpayment) > 0) {
            throw new UnauthorizedApprovalException("Refund exceeds verified overpayment.");
        }

        String staffNumber = readText("Approving officer staff number: ");
        RevenueOfficer officer = findOfficer(staffNumber);

        if (officer == null || !officer.isActive()) {
            throw new UnauthorizedApprovalException("Active approving officer not found.");
        }

        refund.approve(overpayment, officer.getApprovalLimit());

        if (readYesNo("Save approved refund? YES/NO: ")) {
            refunds[refundCount++] = refund;
            System.out.println("Refund approved and saved.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 15. Request / Issue Tax Clearance
    private static void requestClearance() throws ValidationException,
            RecordNotFoundException, UnauthorizedApprovalException {

        if (clearanceCount >= clearances.length) {
            System.out.println("Clearance storage is full.");
            return;
        }

        String id = readText("Clearance ID: ");
        String tin = readText("Taxpayer TIN: ");

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        if (taxpayer == null) {
            throw new RecordNotFoundException("Taxpayer not found.");
        }

        String staffNumber = readText("Approving officer staff number: ");
        RevenueOfficer officer = findOfficer(staffNumber);

        if (officer == null || !officer.isActive()) {
            throw new UnauthorizedApprovalException("Active officer not found.");
        }

        LocalDate requestDate = LocalDate.now();
        LocalDate expiryDate = readDate("Expiry date: ");

        boolean overdue = hasOverdueBalance(tin);
        boolean unresolved = hasUnresolvedDeclaration(tin);

        TaxClearance clearance = new TaxClearance(
                id, taxpayer, requestDate, expiryDate, "PENDING", officer);

        clearance.validate();
        clearance.approve(overdue, unresolved);
        clearance.validate();

        if (readYesNo("Save approved clearance? YES/NO: ")) {
            clearances[clearanceCount++] = clearance;
            System.out.println("Clearance issued.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // 16. Search Record by ID / TIN
    private static void searchRecord() {

        String key = readText("Enter record ID or TIN: ");
        boolean found = false;

        RegisteredTaxpayer taxpayer = findTaxpayerByTin(key);

        if (taxpayer != null) {
            taxpayer.printDetails();
            found = true;
        }

        for (int i = 0; i < individualCount; i++) {
            if (individuals[i].getId().equalsIgnoreCase(key)) {
                individuals[i].printDetails();
                found = true;
            }
        }

        for (int i = 0; i < companyCount; i++) {
            if (companies[i].getId().equalsIgnoreCase(key)) {
                companies[i].printDetails();
                found = true;
            }
        }

        for (int i = 0; i < officerCount; i++) {
            if (officers[i].getId().equalsIgnoreCase(key)
                    || officers[i].getStaffNumber().equalsIgnoreCase(key)) {
                officers[i].printDetails();
                found = true;
            }
        }

        for (int i = 0; i < taxTypeCount; i++) {
            if (taxTypes[i].getId().equalsIgnoreCase(key)) {
                taxTypes[i].printDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching record found.");
        }
    }

    // 17. Update Eligible Record
    private static void updateRecord() throws RecordNotFoundException {

        String tin = readText("Enter taxpayer TIN: ");
        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        if (taxpayer == null) {
            throw new RecordNotFoundException("Taxpayer not found.");
        }

        System.out.println("1. Update email");
        System.out.println("2. Update phone");
        System.out.println("3. Update district");
        System.out.println("4. Update sector");
        System.out.println("5. Update tax office");

        int option = readInteger("Select field: ");

        switch (option) {
            case 1:
                taxpayer.setEmail(readText("New email: "));
                break;
            case 2:
                taxpayer.setPhoneNumber(readText("New phone: "));
                break;
            case 3:
                taxpayer.setDistrict(readText("New district: "));
                break;
            case 4:
                taxpayer.setSector(readText("New sector: "));
                break;
            case 5:
                taxpayer.setTaxOffice(readText("New tax office: "));
                break;
            default:
                System.out.println("Invalid field.");
                return;
        }

        try {
            taxpayer.validate();
            System.out.println("Record updated.");
        } catch (ValidationException e) {
            System.out.println("Update rejected: " + e.getMessage());
        }
    }

    // 18. View Taxpayer Statement
    private static void viewTaxpayerStatement() throws RecordNotFoundException {

        String tin = readText("Taxpayer TIN: ");
        RegisteredTaxpayer taxpayer = findTaxpayerByTin(tin);

        if (taxpayer == null) {
            throw new RecordNotFoundException("Taxpayer not found.");
        }

        taxpayer.printDetails();

        System.out.println("\nOBLIGATIONS");
        for (int i = 0; i < obligationCount; i++) {
            if (obligations[i].getTaxpayer().getTin().equals(tin)) {
                obligations[i].printDetails();
            }
        }

        System.out.println("\nASSESSMENTS");
        for (int i = 0; i < assessmentCount; i++) {
            TaxDeclaration declaration = assessments[i].getDeclaration();

            if (declaration.getObligation().getTaxpayer().getTin().equals(tin)) {
                assessments[i].printDetails();
            }
        }
    }

    // 19. View Outstanding Balances
    private static void viewOutstandingBalances() {

        for (int i = 0; i < assessmentCount; i++) {
            TaxAssessment assessment = assessments[i];

            if (assessment.isActive()) {
                System.out.println(assessment.getAssessmentId()
                        + " | Outstanding: " + getOutstandingBalance(assessment));
            }
        }
    }

    // 20. View Tax Reports
    private static void viewTaxReports() {

        BigDecimal totalPayments = BigDecimal.ZERO;
        BigDecimal totalAssessments = BigDecimal.ZERO;

        for (int i = 0; i < paymentCount; i++) {
            totalPayments = totalPayments.add(payments[i].getAmount());
        }

        for (int i = 0; i < assessmentCount; i++) {
            if (assessments[i].isActive()) {
                totalAssessments = totalAssessments.add(assessments[i].getTotalAmount());
            }
        }

        System.out.println("\n========== TAX REPORT ==========");
        System.out.println("Individual taxpayers: " + individualCount);
        System.out.println("Corporate taxpayers: " + companyCount);
        System.out.println("Revenue officers: " + officerCount);
        System.out.println("Tax types: " + taxTypeCount);
        System.out.println("Obligations: " + obligationCount);
        System.out.println("Declarations: " + declarationCount);
        System.out.println("Assessments: " + assessmentCount);
        System.out.println("Payments: " + paymentCount);
        System.out.println("Total confirmed assessments: " + totalAssessments);
        System.out.println("Total recorded payments: " + totalPayments);
        System.out.println("================================");
    }

    // 21. Demonstrate Polymorphism
    private static void demonstratePolymorphism() {

        TaxParty[] parties = new TaxParty[individualCount + companyCount + officerCount];

        int index = 0;

        for (int i = 0; i < individualCount; i++) {
            parties[index++] = individuals[i];
        }

        for (int i = 0; i < companyCount; i++) {
            parties[index++] = companies[i];
        }

        for (int i = 0; i < officerCount; i++) {
            parties[index++] = officers[i];
        }

        System.out.println("\n--- TaxParty[] POLYMORPHISM ---");

        for (TaxParty party : parties) {
            System.out.println(party.getDisplayName());
            System.out.println(party.getSummary());
            System.out.println("Active: " + party.isActive());
            System.out.println("-------------------------");
        }

        Identifiable[] identifiableRecords = new Identifiable[taxTypeCount + obligationCount + declarationCount
                + assessmentCount + paymentCount + penaltyCount
                + refundCount + clearanceCount];

        index = 0;

        for (int i = 0; i < taxTypeCount; i++) {
            identifiableRecords[index++] = taxTypes[i];
        }

        for (int i = 0; i < obligationCount; i++) {
            identifiableRecords[index++] = obligations[i];
        }

        for (int i = 0; i < declarationCount; i++) {
            identifiableRecords[index++] = declarations[i];
        }

        for (int i = 0; i < assessmentCount; i++) {
            identifiableRecords[index++] = assessments[i];
        }

        for (int i = 0; i < paymentCount; i++) {
            identifiableRecords[index++] = payments[i];
        }

        for (int i = 0; i < penaltyCount; i++) {
            identifiableRecords[index++] = penalties[i];
        }

        for (int i = 0; i < refundCount; i++) {
            identifiableRecords[index++] = refunds[i];
        }

        for (int i = 0; i < clearanceCount; i++) {
            identifiableRecords[index++] = clearances[i];
        }

        System.out.println("\n--- Identifiable[] POLYMORPHISM ---");

        for (Identifiable record : identifiableRecords) {
            System.out.println(record.getId() + " | "
                    + record.getDisplayName() + " | Active: "
                    + record.isActive());
        }
    }

    // Search helper methods

    private static RegisteredTaxpayer findTaxpayerByTin(String tin) {

        for (int i = 0; i < individualCount; i++) {
            if (individuals[i].getTin().equals(tin)) {
                return individuals[i];
            }
        }

        for (int i = 0; i < companyCount; i++) {
            if (companies[i].getTin().equals(tin)) {
                return companies[i];
            }
        }

        return null;
    }

    private static TaxType findTaxType(String id) {
        for (int i = 0; i < taxTypeCount; i++) {
            if (taxTypes[i].getId().equalsIgnoreCase(id)) {
                return taxTypes[i];
            }
        }
        return null;
    }

    private static TaxObligation findObligation(String id) {
        for (int i = 0; i < obligationCount; i++) {
            if (obligations[i].getId().equalsIgnoreCase(id)) {
                return obligations[i];
            }
        }
        return null;
    }

    private static TaxDeclaration findDeclaration(String id) {
        for (int i = 0; i < declarationCount; i++) {
            if (declarations[i].getId().equalsIgnoreCase(id)) {
                return declarations[i];
            }
        }
        return null;
    }

    private static TaxAssessment findAssessment(String id) {
        for (int i = 0; i < assessmentCount; i++) {
            if (assessments[i].getId().equalsIgnoreCase(id)) {
                return assessments[i];
            }
        }
        return null;
    }

    private static RevenueOfficer findOfficer(String staffNumber) {
        for (int i = 0; i < officerCount; i++) {
            if (officers[i].getStaffNumber().equalsIgnoreCase(staffNumber)) {
                return officers[i];
            }
        }
        return null;
    }

    private static void checkDuplicateTaxpayer(String partyId, String tin,
            String nationalId, String companyNumber)
            throws DuplicateRecordException {

        for (int i = 0; i < individualCount; i++) {
            IndividualTaxpayer p = individuals[i];

            if (p.getPartyId().equalsIgnoreCase(partyId)
                    || p.getTin().equals(tin)
                    || (nationalId != null && p.getNationalId().equals(nationalId))) {
                throw new DuplicateRecordException("Duplicate individual taxpayer information.");
            }
        }

        for (int i = 0; i < companyCount; i++) {
            CorporateTaxpayer p = companies[i];

            if (p.getPartyId().equalsIgnoreCase(partyId)
                    || p.getTin().equals(tin)
                    || (companyNumber != null
                            && p.getCompanyRegistrationNo().equals(companyNumber))) {
                throw new DuplicateRecordException("Duplicate corporate taxpayer information.");
            }
        }
    }

    private static BigDecimal getOutstandingBalance(TaxAssessment assessment) {

        BigDecimal balance = assessment.getTotalAmount();

        for (int i = 0; i < penaltyCount; i++) {
            if (penalties[i].getObligation().getId()
                    .equals(assessment.getDeclaration().getObligation().getId())) {
                balance = balance.add(penalties[i].getPenaltyAmount());
            }
        }

        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].getAssessment().getId()
                    .equals(assessment.getId())) {
                balance = balance.subtract(payments[i].getAmount());
            }
        }

        return balance.max(BigDecimal.ZERO);
    }

    private static BigDecimal getOverpayment(TaxAssessment assessment) {
        BigDecimal paid = BigDecimal.ZERO;

        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].getAssessment().getId()
                    .equals(assessment.getId())) {
                paid = paid.add(payments[i].getAmount());
            }
        }

        return paid.subtract(assessment.getTotalAmount()).max(BigDecimal.ZERO);
    }

    private static boolean hasOverdueBalance(String tin) {

        for (int i = 0; i < obligationCount; i++) {
            TaxObligation obligation = obligations[i];

            if (obligation.getTaxpayer().getTin().equals(tin)
                    && obligation.getDueDate().isBefore(LocalDate.now())) {

                for (int j = 0; j < assessmentCount; j++) {
                    TaxAssessment assessment = assessments[j];

                    if (assessment.getDeclaration().getObligation().getId()
                            .equals(obligation.getId())
                            && assessment.isActive()
                            && getOutstandingBalance(assessment).signum() > 0) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private static boolean hasUnresolvedDeclaration(String tin) {

        for (int i = 0; i < declarationCount; i++) {
            TaxDeclaration declaration = declarations[i];

            if (declaration.getObligation().getTaxpayer().getTin().equals(tin)) {

                boolean hasConfirmedAssessment = false;

                for (int j = 0; j < assessmentCount; j++) {
                    if (assessments[j].getDeclaration().getId()
                            .equals(declaration.getId())
                            && assessments[j].isActive()) {
                        hasConfirmedAssessment = true;
                        break;
                    }
                }

                if (!hasConfirmedAssessment
                        && !"REJECTED".equalsIgnoreCase(declaration.getStatus())) {
                    return true;
                }
            }
        }

        return false;
    }
}