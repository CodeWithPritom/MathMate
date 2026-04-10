/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mathmate;

import java.util.Date;

/**
 *
 * @author User
 */
public class SessionData {

    private String startTime;

    public SessionData() {
        this.startTime = new Date().toString();
    }

    public String getStartTime() {
        return startTime;
    }
}
