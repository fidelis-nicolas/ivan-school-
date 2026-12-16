package com.app.ui;

import com.app.service.AcademicSessionService;
import com.app.entity.AcademicSession;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AcademicSessionMenu {
    private final Scanner scanner;
    private final AcademicSessionService academicSessionService;

    public AcademicSessionMenu(AcademicSessionService academicSessionService) {
        this(academicSessionService, new Scanner(System.in));
    }

    public AcademicSessionMenu(AcademicSessionService academicSessionService, Scanner scanner) {
        this.academicSessionService = academicSessionService;
        this.scanner = scanner;
    }

    public void menu() {
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== ACADEMIC SESSION MENU =====");
            System.out.println("1- Create Academic Session");
            System.out.println("2- Update Academic Session");
            System.out.println("3- Delete Academic Session");
            System.out.println("4- Get All Academic Sessions");
            System.out.println("5- Get Academic Session By ID");
            System.out.println("6- Back to Main Menu");

            System.out.print("Enter choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createAcademicSession();
                    break;
                case "2":
                    updateAcademicSession();
                    break;
                case "3":
                    deleteAcademicSession();
                    break;
                case "4":
                    printAllSessions();
                    break;
                case "5":
                    printAcademicSession();
                    break;
                case "6":
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void createAcademicSession() {
        try {
            AcademicSession session = readAcademicSession(null);
            academicSessionService.create(session);
            System.out.println("Academic session created successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateAcademicSession() {
        try {
            int id = readInt("Academic session ID: ");
            AcademicSession existing = academicSessionService.getByID(id);
            if (existing == null) {
                System.out.println("Academic session not found.");
                return;
            }

            AcademicSession updated = readAcademicSession(existing);
            academicSessionService.update(updated);
            System.out.println("Academic session updated successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteAcademicSession() {
        try {
            int id = readInt("Academic session ID: ");
            academicSessionService.delete(id);
            System.out.println("Academic session deleted successfully.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printAllSessions() {
        try {
            java.util.List<AcademicSession> sessions = academicSessionService.getAll();
            if (sessions == null || sessions.isEmpty()) {
                System.out.println("No academic sessions found.");
                return;
            }
            for (AcademicSession session : sessions) {
                printAcademicSession(session);
            }
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printAcademicSession() {
        try {
            int id = readInt("Academic session ID: ");
            AcademicSession session = academicSessionService.getByID(id);
            if (session == null) {
                System.out.println("Academic session not found.");
            } else {
                printAcademicSession(session);
            }
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private AcademicSession readAcademicSession(AcademicSession existing) {
        System.out.print("Session name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Session name cannot be empty.");
        }

        LocalDate startDate = readDate("Start date (yyyy-MM-dd): ");
        LocalDate endDate = readDate("End date (yyyy-MM-dd): ");
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }
        Boolean isCurrent = readBoolean("Is current session (true/false): ");

        AcademicSession session = existing == null ? new AcademicSession() : existing;
        session.setSessionName(name);
        session.setStartDate(startDate);
        session.setEndDate(endDate);
        session.setCurrent(isCurrent);
        return session;
    }

    private void printAcademicSession(AcademicSession session) {
        System.out.println("ID: " + session.getSessionId()
                + " | Name: " + session.getSessionName()
                + " | Start: " + session.getStartDate()
                + " | End: " + session.getEndDate()
                + " | Current: " + session.getCurrent());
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
