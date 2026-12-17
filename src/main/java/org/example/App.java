package org.example;

import CRUD.*;
import UI.Elements;
import database.*;

import java.sql.Connection;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class App {
    public static void main(String[] args) {

        SomeUtils tools = new SomeUtils();
        Connection conn = Connector.getConnection();
        CRUD operations = new CRUD(conn);

        String[] menuOptions = {
                "VIEW EMPLOYEES",
                "CREATE ENTRIES",
                "DELETE BY ID",
                "SEARCH BY ID",
                "EXIT"
        };
        boolean exit = false;

        while (!exit) {
            Elements.makeMenu(menuOptions);
            System.out.print("ENTER YOUR CHOICE:");
            int input = tools.parseInt( tools.takeString() );

            if (input == -1) {
                System.out.println("WRONG INPUT!");
                continue;
            }

            switch (input) {
                case 1 -> {
                    operations.getAllEmployees();
                    System.out.println("enter anything to return!..");
                    tools.takeString();
                }
                case 2 -> {
                    System.out.println("enter name");
                    String name = tools.takeString();
                    System.out.println("enter age");
                    int age = tools.parseInt(tools.takeString());
                    System.out.println("enter designation");
                    String designation = tools.takeString();
                    System.out.println("enter exp");
                    int exp = tools.parseInt(tools.takeString());

                    boolean success = operations.addEmployee(name, age, designation, exp);
                    if (success) {
                        System.out.println("ADDED!");
                    } else {
                        System.out.println("CANNOT ADD!");
                    }

                }
                case 3 -> {
                    System.out.println("enter the id to delete");
                    int id = tools.parseInt(tools.takeString());
                    if (id == -1) {
                        System.out.println("NOT A VALID INPUT!");
                        continue;
                    }
                    operations.deleteById(id);
                }

                case 4 -> {
                    System.out.println("enter the id to delete");
                    int id = tools.parseInt(tools.takeString());
                    if (id == -1) {
                        System.out.println("NOT A VALID INPUT!");
                        continue;
                    }
                    operations.searchById(id);
                    System.out.println("enter anything to return!..");
                    tools.takeString();
                }

                case 5 -> {
                    System.out.println("Thankyou for using");
                    exit = true;
                }
            }
        }
    }
}
