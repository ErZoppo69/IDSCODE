import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OTPBound extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Verifica Sicurezza (OTP)");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Text title = new Text("Verifica OTP");
        title.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
        grid.add(title, 0, 0, 2, 1);

        Label infoLabel = new Label("Inserisci il codice OTP inviato:");
        grid.add(infoLabel, 0, 1, 2, 1);

        TextField otpField = new TextField();
        grid.add(otpField, 0, 2, 2, 1);

        Button verifyBtn = new Button("Verifica Codice");
        grid.add(verifyBtn, 1, 3);

        Scene scene = new Scene(grid, 380, 220);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}