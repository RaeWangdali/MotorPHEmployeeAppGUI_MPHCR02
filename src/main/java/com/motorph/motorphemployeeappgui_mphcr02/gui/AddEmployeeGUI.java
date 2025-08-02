/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.gui;

import com.motorph.motorphemployeeappgui_mphcr02.data.EmployeeManager;
import com.motorph.motorphemployeeappgui_mphcr02.model.Employee;
import com.motorph.motorphemployeeappgui_mphcr02.util.EmployeeValidator;

import javax.swing.*;
import java.awt.*;

public class AddEmployeeGUI extends JFrame {
    private JTextField[] fields = new JTextField[13];
    private static final String[] labels = {
        "Employee ID", "Last Name", "First Name", "SSS Number", "PhilHealth Number", "TIN", "Pag-IBIG Number", "Basic Salary", "Rice Subsidy", "Phone Allowance", "Clothing Allowance", "Gross Semi-Monthly Rate", "Hourly Rate"
    };
    
    public AddEmployeeGUI(EmployeeManager manager, EmployeeViewerGUI viewer) {
        setTitle("Add New Employee");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(0, 1));
        
        for (int i = 0; i < labels.length; i++) {
            add(new JLabel(labels[i]));
            fields[i] = new JTextField();
            add(fields[i]);
        }
        
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            String[] data = new String [13];
            for (int i = 0; i < 13; i++) data[i] = fields[i].getText();
            
            if (!EmployeeValidator.isValid(data)) {
                JOptionPane.showMessageDialog(this, "Invalid input. Check fields.");
                return;
            }
            
            Employee emp = new Employee(data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7], data[8], data[9], data[10], data[11], data[12]);
            
            manager.addEmployee(emp);
            viewer.refreshTable();
            dispose();
        });
        
        add(saveButton);
    }
}