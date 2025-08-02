/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.gui;

import com.motorph.motorphemployeeappgui_mphcr02.auth.AuthManager;

import javax.swing.*;

public class LoginScreen {
    public static void main(String[] args) {
        AuthManager auth = new AuthManager();
        String username = JOptionPane.showInputDialog(null, "Enter Username:");
        String password = JOptionPane.showInputDialog(null, "Enter Password:");

        if (auth.isValidUser(username, password)) {
            SwingUtilities.invokeLater(() -> new EmployeeViewerGUI().setVisible(true));
        } else {
            JOptionPane.showMessageDialog(null, "Invalid credentials.");
        }
    }
}
