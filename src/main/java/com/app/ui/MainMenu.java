package com.app.ui;

import com.app.dao.AcademicSessionDAO;
import com.app.dao.TermDAO;
import com.app.service.AcademicSessionServiceImpl;
import com.app.service.TermServiceImpl;

import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner;
    private final AcademicSessionMenu academicSessionMenu;
    private final TermMenu termMenu;

    public MainMenu() {
        this(new Scanner(System.in));
    }

    public MainMenu(Scanner scanner) {
        this.scanner = scanner;
        this.academicSessionMenu =
                new AcademicSessionMenu(new AcademicSessionServiceImpl(new AcademicSessionDAO()));
        this.termMenu =
                new TermMenu(new TermServiceImpl(new TermDAO()));
    }

    public void start() {
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1- Academic Session Menu");
            System.out.println("2- Term Menu");
            System.out.println("3- Student Menu");
            System.out.println("4- Parent Menu");
            System.out.println("5- Teacher Menu");
            System.out.println("6- Exit");

            System.out.print("Enter option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    academicSessionMenu.menu();
                    break;
                case "2":
                    termMenu.menu();
                    break;
                case "3":
                case "4":
                case "5":
                    System.out.println("This menu is not implemented yet.");
                    break;
                case "6":
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
