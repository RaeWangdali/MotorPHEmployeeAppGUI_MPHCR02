/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.util;

public class EmployeeValidator {
    public static boolean isValid(String[] data) {
        if (data.length != 13) return false;
        for (String s : data) {
            if (s == null || s.trim().isEmpty()) return false;
            
        }
        return true;
    }
}