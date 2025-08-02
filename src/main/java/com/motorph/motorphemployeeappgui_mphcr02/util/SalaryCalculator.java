/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui_mphcr02.util;

import com.motorph.motorphemployeeappgui_mphcr02.model.Employee;

public class SalaryCalculator {
    public static String computeSalary(Employee emp, String month) {
        try {
            double base = Double.parseDouble(emp.getBasicSalary());
            double rice = Double.parseDouble(emp.getRiceSubsidy());
            double phone = Double.parseDouble(emp.getPhoneAllowance());
            double clothing = Double.parseDouble(emp.getClothingAllowance());
            
            double total = base + rice + phone + clothing;
            return String.format("%.2f", total);
        } catch (Exception e) {
            return "Error computing salary.";
        }
    }
}
