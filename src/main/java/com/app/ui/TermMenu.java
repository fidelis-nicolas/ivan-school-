package com.app.ui;

import com.app.service.TermService;
import com.app.entity.Term;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TermMenu {
    private final Scanner scanner;
    private final TermService termService;

    public TermMenu(TermService termService) {
        this(termService, new Scanner(System.in));
    }

    public TermMenu(TermService termService, Scanner scanner) {
        this.termService = termService;
        this.scanner = scanner;
    }

    public void menu() {
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== TERM MENU =====");
            System.out.println("1- Create Term");
            System.out.println("2- Update Term");
            System.out.println("3- Delete Term");
            System.out.println("4- Get all Terms");
            System.out.println("5- Get Term By ID");
            System.out.println("6- Back to Main Menu");

            System.out.print("Enter choice: ");
            String choice = scanner.nextLine();


            switch (choice) {
                case "1":
                    createTerm();
                    break;
                case "2":
                    updateTerm();
                    break;
                case "3":
                    deleteTerm();
                    break;
                case "4":
                    printAllTerms();
                    break;

                case "5":
                    printTerm();
                    break;

                case "6":
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public void createTerm() {
        try {
            Term term = readTerm(null);
            termService.create(term);
            System.out.println("Term created successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateTerm() {
        try {
            int id = readInt("Term ID: ");
            Term existing = termService.getTermByID(id);
            if (existing == null) {
                System.out.println("Term not found.");
                return;
            }

            Term updated = readTerm(existing);
            termService.update(updated);
            System.out.println("Term updated successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteTerm() {
        try {
            int id = readInt("Term ID: ");
            termService.delete(id);
            System.out.println("Term deleted successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printAllTerms() {
        try {
            java.util.List<Term> terms = termService.getAll();
            if (terms == null || terms.isEmpty()) {
                System.out.println("No terms found.");
                return;
            }
            for (Term term : terms) {
                printTerm(term);
            }
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printTerm() {
        try {
            int id = readInt("Term ID: ");
            Term term = termService.getTermByID(id);
            if (term == null) {
                System.out.println("Term not found.");
            } else {
                printTerm(term);
            }
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private Term readTerm(Term existing) {
        int sessionId = readInt("Academic session ID: ");
        Term.TermName termName = readTermName();
        LocalDate startDate = readDate("Start date (yyyy-MM-dd): ");
        LocalDate endDate = readDate("End date (yyyy-MM-dd): ");
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }
        Boolean isCurrent = readBoolean("Is current term (true/false): ");

        Term term = existing == null ? new Term() : existing;
        term.setSessionId(sessionId);
        term.setTermName(termName);
        term.setStartDate(startDate);
        term.setEndDate(endDate);
        term.setCurrent(isCurrent);
        return term;
    }

    private Term.TermName readTermName() {
        while (true) {
            System.out.print("Term name (First/Second/Third): ");
            String value = scanner.nextLine().trim();
            try {
                return Term.TermName.valueOf(value.substring(0, 1).toUpperCase()
                        + value.substring(1).toLowerCase());
            } catch (RuntimeException e) {
                System.out.println("Please enter First, Second, or Third.");
            }
        }
    }

    private void printTerm(Term term) {
        System.out.println("ID: " + term.getTermId()
                + " | Session ID: " + term.getSessionId()
                + " | Term: " + term.getTermName()
                + " | Start: " + term.getStartDate()
                + " | End: " + term.getEndDate()
                + " | Current: " + term.getCurrent());
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Please enter a valid date in yyyy-MM-dd format.");
            }
        }
    }

    private Boolean readBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim().toLowerCase();
            if (value.equals("true") || value.equals("yes") || value.equals("y") || value.equals("1")) {
                return true;
            }
            if (value.equals("false") || value.equals("no") || value.equals("n") || value.equals("0")) {
                return false;
            }
            System.out.println("Please enter true or false.");
        }
    }
}

