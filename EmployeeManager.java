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
            return; 
        }
        // ===========================================

        // Check arguments
        if (args[0].equals("l")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String employeeLine = reader.readLine();
                String[] employeeList = employeeLine.split(",");

                for (String employee : employeeList) {
                    System.out.println(employee);
                }

            } catch (Exception exception) {}

            System.out.println("Data Loaded.");

        } else if (args[0].equals("s")) {
