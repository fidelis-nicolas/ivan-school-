package com.app.ui;

import com.app.entity.AcademicSession;
import com.app.service.AcademicSessionService;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.Scanner;

public class AcademicSessionMenu {
    private final Scanner scanner = new Scanner(System.in);
    private AcademicSessionService academicSessionService;

    public AcademicSessionMenu(AcademicSessionService academicSessionService) {
        this.academicSessionService = academicSessionService;
    }

    public void menu() {
        boolean isRunning = true;

        while (isRunning) {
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
                    updateAcademicSession();;
                    break;
                case "3":
                    delete();
                    break;
                case "4":
                   getAllAcademicSession();
                    break;
                case "5":
                    getById();
                    break;
                case "6":
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    public void getAllAcademicSession(){
        for(AcademicSession academicSession: academicSessionService.getAll()){
            System.out.println(academicSession.getSessionName());
            System.out.println(academicSession.getSessionId());
            System.out.println(academicSession.getCurrent());
            System.out.println(academicSession.getStartDate());
            System.out.println(academicSession.getCreatedAt());
        }

    }

    public void createAcademicSession(){
        System.out.println("Session name ");
        String sesionName = scanner.nextLine();
        System.out.println("Start date ");
        String startDate = scanner.nextLine();
        System.out.println("End date ");
        String endDate = scanner.nextLine();
        System.out.println("Is the session current yes/no ");
        String current = scanner.nextLine();
        boolean isCurrent = false;
        if (current.equalsIgnoreCase("yes")){
        isCurrent = true;
        }
        AcademicSession academicSession = new AcademicSession();
        academicSession.setSessionName(sesionName);
        academicSession.setStartDate(LocalDate.parse(startDate));
        academicSession.setEndDate(LocalDate.parse(endDate));
        academicSession.setCurrent(isCurrent);

        academicSessionService.create(academicSession);
    }

    public void updateAcademicSession (){
        System.out.println("Enter the id of the academic session: ");
        int id = scanner.nextInt();
        System.out.println("Session name ");
        String sesionName = scanner.next();
        System.out.println("Start date in YYYY-MM-DD format");
        String startDate = scanner.next();
        System.out.println("End date in YYYY-MM-DD format");
        String endDate = scanner.next();
        System.out.println("Is the session current yes/no ");
        String current = scanner.next();
        boolean isCurrent = false;
        if (current.equalsIgnoreCase("yes")){
            isCurrent = true;
        }
        AcademicSession academicSession = new AcademicSession();
        academicSession.setSessionId(id);
        academicSession.setSessionName(sesionName);
        academicSession.setStartDate(LocalDate.parse(startDate));
        academicSession.setEndDate(LocalDate.parse(endDate));
        academicSession.setCurrent(isCurrent);

        academicSessionService.update(academicSession);
    }

    public void delete (){
        System.out.println("Enter academic session id: ");
        int id = scanner.nextInt();
        academicSessionService.delete(id);
    }
    public void getById () {
        System.out.println("Enter academic session id: ");
        int id = scanner.nextInt();
        System.out.println(academicSessionService.getByID(id));
    }
}
