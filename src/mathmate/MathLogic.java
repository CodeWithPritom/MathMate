/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mathmate;

/**
 *
 * @author User
 */
public class MathLogic {
    public double calculate(double a, double b, String op) throws ZeroDivisionException {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": 
                if (b == 0) throw new ZeroDivisionException("Cannot divide by zero!");
                return a / b;
            default: return 0;
        }
    }
}
