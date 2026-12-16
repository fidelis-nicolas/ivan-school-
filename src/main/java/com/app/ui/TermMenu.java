package com.app.ui;

import com.app.service.TermService;
import com.app.service.TermServiceImpl;

import java.util.Scanner;

public class TermMenu {
    private final Scanner scanner = new Scanner(System.in);
    private TermService termService;

    public TermMenu(TermService termService) {
        this.termService = termService;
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

            System.out.println("Enter choise: ");
            String choise = scanner.nextLine();


            switch (choise) {
                case "1":
                    termService.create();
                    break;
                case "2":
                    termService.update();
                    break;
                case "3":
                    termService.delete();
                    break;
                case "4":
                    termService.getAll();
                    break;

                case "5":
                    termService.getTermByID();
                    break;

                case "6":
                    isRunning = false;

                default:
                    System.out.println("Invalid choise. Please try again");

            }
        }

    }

    public void createTerm(){

    }
}

