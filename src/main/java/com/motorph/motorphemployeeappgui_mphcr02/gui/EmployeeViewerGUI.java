/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.gui;

import com.motorph.motorphemployeeappgui_mphcr02.data.EmployeeManager;
import com.motorph.motorphemployeeappgui_mphcr02.model.Employee;
        
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeeViewerGUI extends JFrame {
    private EmployeeManager manager;
    private JTable table;
    
    public EmployeeViewerGUI() {
        setTitle("Employee Viewer");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        manager = new EmployeeManager();
        table = new JTable();
        refreshTable();
        
        JButton viewButton = new JButton("View Employee");
        JButton addButton = new JButton("Add New Employee");
        
        viewButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                String empID = table.getValueAt(row, 0).toString();
                Employee emp = manager.getEmployeeByID(empID);
                new EmployeeDetailsGUI(emp).setVisible(true);
            }
        });
        
        addButton.addActionListener(e -> new AddEmployeeGUI(manager, this).setVisible(true));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(viewButton);
        buttonPanel.add(addButton);
        
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    public void refreshTable() {
        String[] cols = {"Employee ID", "Last Name", "First Name"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Employee e : manager.getEmployees()) {
            model.addRow(new String[]{e.getEmployeeID(), e.getLastName(), e.getFirstName()});
        }
        table.setModel(model);
    }
}