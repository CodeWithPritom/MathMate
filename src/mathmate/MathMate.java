/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mathmate;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
/**
 *
 * @author User
 */
public class MathMate extends Application {

    /**
     * @param args the command line arguments
     */
 @Override
    public void start(Stage stage) {
        AppConfig config = new AppConfig();
        SessionData session = new SessionData();
        System.out.println("App: " + config.appName + " started at " + session.getStartTime());
        
        CalculatorUI ui = new CalculatorUI();
        Scene scene = new Scene(ui.getLayout(), 350, 500);
        stage.setTitle(config.appName);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
