/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.data;

import com.motorph.motorphemployeeappgui_mphcr02.model.Employee;
import org.apache.commons.csv.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class EmployeeManager {
    private static final String EMPLOYEE_CSV_FILE = "employees.csv";
    private List<Employee> employees;

    public EmployeeManager() {
        employees = loadEmployees();
    }

    private List<Employee> loadEmployees() {
        List<Employee> employeeList = new ArrayList<>();
        try (Reader reader = new InputStreamReader(new FileInputStream(EMPLOYEE_CSV_FILE), StandardCharsets.UTF_8)) {
            CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            for (CSVRecord record : parser) {
                Employee emp = new Employee(
                    record.get("Employee ID"),
                    record.get("Last Name"),
                    record.get("First Name"),
                    record.get("SSS Number"),
                    record.get("PhilHealth Number"),
                    record.get("TIN"),
                    record.get("Pag-IBIG Number"),
                    record.get("Basic Salary"),
                    record.get("Rice Subsidy"),
                    record.get("Phone Allowance"),
                    record.get("Clothing Allowance"),
                    record.get("Gross Semi-Monthly Rate"),
                    record.get("Hourly Rate")
                );
                employeeList.add(emp);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return employeeList;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
        saveEmployeeToCSV(emp);
    }

    private void saveEmployeeToCSV(Employee emp) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EMPLOYEE_CSV_FILE, true))) {
            writer.write(String.join(",", new String[]{
                emp.getEmployeeID(), emp.getLastName(), emp.getFirstName(),
                emp.getSssNumber(), emp.getPhilHealthNumber(), emp.getTinNumber(),
                emp.getPagIbigNumber(), emp.getBasicSalary(), emp.getRiceSubsidy(),
                emp.getPhoneAllowance(), emp.getClothingAllowance(),
                emp.getGrossSemiMonthlyRate(), emp.getHourlyRate()
            }));
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Employee getEmployeeByID(String employeeID) {
        for (Employee emp : employees) {
            if (emp.getEmployeeID().equals(employeeID)) {
                return emp;
            }
        }
        return null;
    }
}
