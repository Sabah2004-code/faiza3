// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // ===== Argument Count Check (Task #2) =====
        if (args.length != 1) {
            System.out.println("Error: Wrong number of arguments!");
            System.out.println("Usage examples:");
            System.out.println("  java EmployeeManager l");
            System.out.println("  java EmployeeManager s");
            System.out.println("  java EmployeeManager +John");
            System.out.println("  java EmployeeManager ?John");
            System.out.println("  java EmployeeManager c");
            System.out.println("  java EmployeeManager uJohn");
            System.out.println("  java EmployeeManager dJohn");
            return; // terminate early
        }
        // ===========================================

        // Check arguments
        if (args[0].equals("l")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String l = r.readLine();
                String[] e = l.split(",");

                for (String emp : e) {
                    System.out.println(emp);
                }

            } catch (Exception e) {}

            System.out.println("Data Loaded.");

        } else if (args[0].equals("s")) {
