package org.example;

import java.util.Scanner;

public class SomeUtils {

    Scanner reader = new Scanner(System.in);

    public String takeString() {
        return reader.nextLine();
    }

    public int parseInt(String input) {
        int output = -1;
        try {
            output = Integer.parseInt(input.trim());
        } catch (Exception e) {
            System.out.println("NOT AN INT");
        }
        return output;
    }

}
