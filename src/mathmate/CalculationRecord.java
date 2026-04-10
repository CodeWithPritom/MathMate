/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mathmate;

/**
 *
 * @author User
 */
public class CalculationRecord {
     private double num1, num2, result;
    private String operation;

    public CalculationRecord(double n1, double n2, String op, double res) {
        this.num1 = n1; this.num2 = n2; this.operation = op; this.result = res;
    }
    @Override
    public String toString() {
        return num1 + " " + operation + " " + num2 + " = " + result;
    }
}
