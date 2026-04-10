/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mathmate;

/**
 *
 * @author User
 */
public class InputChecker {
    public double parse(String text) throws InvalidInputException {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Please enter valid numbers!");
        }
    }
}
