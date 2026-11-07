package com.app.ui;

import com.app.ui.AcademicSessionMenu;
import com.app.dao.AcademicSessionDAO;
import com.app.service.AcademicSessionServiceImpl;

import java.util.Scanner;

public class MainMenu{
    private Scanner scanner = new Scanner(System.in);
    private AcademicSessionMenu academicSessionMenu =
            new AcademicSessionMenu(new AcademicSessionServiceImpl(new AcademicSessionDAO()));


    public void start(){
        boolean isRunning = true;

        while (isRunning){
            System.out.println("1- Academic Session Menu");
            System.out.println("2- Term Menu");
            System.out.println("3- Student Menu");
            System.out.println("4- Parent Menu");
            System.out.println("5- Teacher Menu");

            System.out.print("Enter option: ");
            String choice = scanner.nextLine();

            switch (choice){
                case "1":
                    academicSessionMenu.menu();
                    break;
                case "2":
                    System.out.println();
                    break;
            }

        }
    }
}
