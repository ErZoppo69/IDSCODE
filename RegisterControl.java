import javafx.application.Platform;
import javafx.stage.Stage;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RegisterControl {

    private Stage currentStage;
    private static final String SERVER_URL = "http://localhost:8080/api/registrazione";
    private String nome;
    private String cognome;
    private String email;
    private String cf;
    private String pw;
    private String repeatPw;

    public RegisterControl(Stage stage) {
        this.currentStage = stage;
    }

    // Riceve i valori inviati da sendCredentials della Boundary




    public void checkEmptyForm(String nome, String cognome, String email, 
                                     String cf, String pw, String repeatPw){
         if(nome.equals("")){
            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "nessun nome inserito!");
            return ;
        }else if(cognome.equals("")){
            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "nessun cognome inserito!");
            return ;
        }else if(email.equals("")){
            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "nessuna email inserita!");
            return ;
        }else if(cf.equals("")){
            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "nessun codice fiscale inserita!");
            return ;
        }else if(pw.equals("")){
            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "nessuna password inserita!");
            return ;
        }else if(repeatPw.equals("")){
            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "Campo ripeti password vuoto!");
            return;
        }
        if(checkPasswords(pw,repeatPw)!=0){

            this.sendRequestUniqueData(email,cf);

        }else{

            ErrorBound errorBound = new ErrorBound();
            errorBound.vedi("Validazione fallita: " + "campi password e ripeti password diversi!");
            return;

        }
    
    }


    public int checkPasswords(String pw,String repeatPw){

        if(pw.equals(repeatPw)){

            return 1;

        }else{

            return 0;

        }


    }

        public void sendRequestUniqueData(String email, String cf) {
        
                                      
        
        // Impacchettamento per l'architettura Three-Tier
        String jsonPayload = String.format(
            "{\"email\":\"%s\", \"codiceFiscale\":\"%s\"}",
             email, cf
        );

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(SERVER_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
              .thenAccept(response -> {
                  Platform.runLater(() -> {
                      if (response.statusCode() == 200) {
                          // Successo: Il Control disattiva lo Stage corrente e istanzia l'OTPBound
                          currentStage.close(); 
                          
                          OTPBound otpWindow = new OTPBound();
                          Stage otpStage = new Stage();
                          try {
                              otpWindow.start(otpStage);
                          } catch (Exception e) {
                              e.printStackTrace();
                          }
                      } else {
                          // Fallimento controlli: Il Control istanzia la Boundary dell'Errore eseguendo vedi()
                          ErrorBound errorBound = new ErrorBound();
                          errorBound.vedi("Validazione fallita: " + response.body());
                      }
                  });
              })
              .exceptionally(ex -> {
                  Platform.runLater(() -> {
                      ErrorBound errorBound = new ErrorBound();
                      errorBound.vedi("Impossibile connettersi al server dell'applicazione.");
                  });
                  return null;
              });
    }




}