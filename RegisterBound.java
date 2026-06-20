import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class RegisterBound extends Application {

    private GridPane grid;
    private RegisterControl controller;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Registrazione (Client)");
        
        // Inizializzazione del Control associandogli lo Stage principale per il cambio scene
        this.controller = new RegisterControl(primaryStage);
        
        grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        mostraFormRegistrazione();

        Scene scene = new Scene(grid, 450, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void mostraFormRegistrazione() {
        Text scenetitle = new Text("Registrazione");
        scenetitle.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
        grid.add(scenetitle, 0, 0, 2, 1);

        TextField nameField = new TextField();
        grid.add(new Label("Nome:"), 0, 1); grid.add(nameField, 1, 1);

        TextField surnameField = new TextField();
        grid.add(new Label("Cognome:"), 0, 2); grid.add(surnameField, 1, 2);

        TextField emailField = new TextField();
        grid.add(new Label("Email:"), 0, 3); grid.add(emailField, 1, 3);

        TextField cfField = new TextField();
        grid.add(new Label("Codice Fiscale:"), 0, 4); grid.add(cfField, 1, 4);

        PasswordField pwField = new PasswordField();
        grid.add(new Label("Password:"), 0, 5); grid.add(pwField, 1, 5);

        PasswordField repeatPwField = new PasswordField();
        grid.add(new Label("Ripeti Password:"), 0, 6); grid.add(repeatPwField, 1, 6);

        Button btn = new Button("Registrati");
        HBox hbBtn = new HBox(10);
        hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
        hbBtn.getChildren().add(btn);
        grid.add(hbBtn, 1, 7);

        // 1. L'utente clicca (Interazione Utente -> Boundary)
        btn.setOnAction(e -> {
            // 2. Viene invocata la funzione locale della Boundary come da flusso
            sendCredentials(
                nameField.getText(), 
                surnameField.getText(), 
                emailField.getText(), 
                cfField.getText(), 
                pwField.getText(), 
                repeatPwField.getText()
            );
        });
    }

    // Funzione interna alla Boundary che fa da ponte inviando i dati al Control
    private void sendCredentials(String nome, String cognome, String email, 
                                 String cf, String pw, String repeatPw) {
        // 3. La Boundary invia i valori direttamente al Control senza validazioni locali preventive
        controller.checkEmptyForm(nome, cognome, email, cf, pw, repeatPw);
    }

    public static void main(String[] args) {
        launch(args);
    }
}