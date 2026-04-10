/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mathmate;
import javafx.scene.control.*; // এটি Label, TextField, TextArea, Button, Alert সব একসাথে নিয়ে আসবে
import javafx.scene.layout.VBox;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
/**
 *
 * @author User
 */
public class CalculatorUI {
    private TextField t1 = new TextField(), t2 = new TextField();
    private Label resLabel = new Label("Result: ");
    private TextArea historyArea = new TextArea();
    private MathLogic logic = new MathLogic();
    private FileSaver saver = new FileSaver();
    private InputChecker checker = new InputChecker();

    public VBox getLayout() {
        t1.setPromptText("Number 1"); t2.setPromptText("Number 2");
        Button btnAdd = new Button("+"), btnSub = new Button("-"), 
               btnMul = new Button("*"), btnDiv = new Button("/"),
               btnHist = new Button("Show History");

        btnAdd.setOnAction(e -> process("+"));
        btnSub.setOnAction(e -> process("-"));
        btnMul.setOnAction(e -> process("*"));
        btnDiv.setOnAction(e -> process("/"));
        btnHist.setOnAction(e -> historyArea.setText(saver.read()));

        VBox layout = new VBox(10, t1, t2, btnAdd, btnSub, btnMul, btnDiv, resLabel, btnHist, historyArea);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");
        return layout;
    }

    private void process(String op) {
        try {
            double n1 = checker.parse(t1.getText());
            double n2 = checker.parse(t2.getText());
            double res = logic.calculate(n1, n2, op);
            
            CalculationRecord record = new CalculationRecord(n1, n2, op, res);
            resLabel.setText("Result: " + res);
            saver.save(record.toString());
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage());
            alert.show();
        }
    }
}
