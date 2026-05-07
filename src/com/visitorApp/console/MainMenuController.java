package com.visitorApp.console;

import java.util.Scanner;

import com.visitorApp.session.SessionManager;

public class MainMenuController {

    public static void main(String[] args) {

        LoginModule.login();

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== Visitor Management System =====");

            System.out.println("1. Add Entry");
            System.out.println("2. Display Entries");
            System.out.println("3. Search Entry");

            if("ADMIN".equals(SessionManager.role)) {

                System.out.println("4. Delete Entry");
                System.out.println("5. Update Entry");
                System.out.println("6. Create New User");
                System.out.println("7. Exit");

            }
            else {

                System.out.println("4. Exit");

            }

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();   

            if("ADMIN".equals(SessionManager.role)) {

                switch(choice) {

                    case 1:
                        DatabaseInsert.saveEntry(
                            Validation.getVisitorEntry());
                        break;

                    case 2:
                        DatabaseDisplay.displayAll();
                        break;

                    case 3:
                        DatabaseSearch.searchEntries();
                        break;

                    case 4:
                        DatabaseDelete.deleteEntries();
                        break;

                    case 5:
                        UpdateModule.updateVisitor();
                        break;

                    case 6:
                        CreateUserModule.createUser();
                        break;

                    case 7:
                        System.out.println("Thank you for using system.");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice");

                }

            }
            else {

                switch(choice) {

                    case 1:
                        DatabaseInsert.saveEntry(
                            Validation.getVisitorEntry());
                        break;

                    case 2:
                        DatabaseDisplay.displayAll();
                        break;

                    case 3:
                        DatabaseSearch.searchEntries();
                        break;

                    case 4:
                        System.out.println(
                            "Thank you for using system.");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice");

                }

            }

        }

    }

}