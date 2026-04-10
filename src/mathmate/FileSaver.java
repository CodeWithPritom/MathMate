/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mathmate;
import java.io.*;
/**
 *
 * @author User
 */
public class FileSaver {
    private String file = "history.txt";
    public void save(String record) {
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            out.println(record);
        } catch (IOException e) { System.out.println("File Error"); }
    }
    public String read() {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
        } catch (IOException e) { return "No history found."; }
        return sb.toString();
    }
}
