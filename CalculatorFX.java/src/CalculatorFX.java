import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CalculatorFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label lblNum1 = new Label("Number 1:");
        Label lblNum2 = new Label("Number 2:");
        Label lblResult = new Label("Result: ");

        TextField txtNum1 = new TextField();
        TextField txtNum2 = new TextField();

        Button btnAdd = new Button("Add");
        Button btnSub = new Button("Subtract");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(lblNum1, 0, 0);
        grid.add(txtNum1, 1, 0);
        grid.add(lblNum2, 0, 1);
        grid.add(txtNum2, 1, 1);
        grid.add(btnAdd, 0, 2);
        grid.add(btnSub, 1, 2);
        grid.add(lblResult, 0, 3, 2, 1);

        btnAdd.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                lblResult.setText("Result: " + (n1 + n2));
            } catch (NumberFormatException ex) {
                lblResult.setText("Invalid input!");
            }
        });

        btnSub.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                lblResult.setText("Result: " + (n1 - n2));
            } catch (NumberFormatException ex) {
                lblResult.setText("Invalid input!");
            }
        });

        Scene scene = new Scene(grid, 300, 200);
        primaryStage.setTitle("Simple Calculator (JavaFX)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
