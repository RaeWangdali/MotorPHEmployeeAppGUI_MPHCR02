/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.gui;

import com.motorph.motorphemployeeappgui_mphcr02.model.Employee;
import com.motorph.motorphemployeeappgui_mphcr02.util.SalaryCalculator;

import javax.swing.*;
import java.awt.*;

public class EmployeeDetailsGUI extends JFrame {
    public EmployeeDetailsGUI(Employee emp) {
        setTitle("EmployeeDetails");
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Name: " + emp.getFirstName() + " " + emp.getLastName()));
        panel.add(new JLabel("Employee ID: " + emp.getEmployeeID()));
        panel.add(new JLabel("SSS: " + emp.getSssNumber()));
        panel.add(new JLabel("PhilHealth: " + emp.getPhilHealthNumber()));
        panel.add(new JLabel("TIN: " + emp.getTinNumber()));
        panel.add(new JLabel("Pag-IBIG: " + emp.getPagIbigNumber()));
        
        JComboBox<String> monthBox = new JComboBox<>(new String[]{
            "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"
        });
        JLabel salaryLabel = new JLabel("Salary: ");
        
        JButton compute = new JButton("Compute Salary");
        compute.addActionListener(e -> {
            String result = SalaryCalculator.computeSalary(emp, (String) monthBox.getSelectedItem());
            salaryLabel.setText("Salary: " + result);
        });
        
        panel.add(monthBox);
        panel.add(compute);
        panel.add(salaryLabel);
        
        add(panel);
    }
}
