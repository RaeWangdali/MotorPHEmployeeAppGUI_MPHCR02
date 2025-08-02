package com.motorph.motorphemployeeappgui_mphcr02.auth;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AuthManager {

    private static final String LOGIN_CREDENTIALS_FILE = "src/main/resources/login_credentials.csv";

    public boolean isValidUser(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(LOGIN_CREDENTIALS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String lastName = parts[0].trim().toLowerCase();
                    String firstName = parts[1].trim().toLowerCase();

                    String validUsername = (firstName.charAt(0) + lastName).toLowerCase();  // e.g. mgarcia
                    String validPassword = "pass" + lastName;                               // e.g. passgarcia

                    if (username.equals(validUsername) && password.equals(validPassword)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading login credentials: " + e.getMessage());
        }
        return false;
    }
}
