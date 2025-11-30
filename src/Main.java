import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {
    private int seconds = 0;
    private Timeline timer;

    @Override
    public void start(Stage stage){

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(15));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        Label firstNameLabel = new Label("Förnamn:");
        TextField firstNameField = new TextField();
        firstNameField.setPrefWidth(400);

        Label lastNameLabel = new Label("Efternamn: ");
        TextField lastNameField = new TextField();
        lastNameField.setPrefWidth(400);

        Label phoneNumberLabel = new Label("Telefonnummer: ");
        TextField phoneNumberField = new TextField();
        phoneNumberField.setPrefWidth(400);

        Label addressLabel = new Label("Hemadress");
        TextField addressField = new TextField();
        addressField.setPrefWidth(400);

        Button saveButton = new Button("Spara");
        Label saveLabel = new Label();
        TextArea textArea = new TextArea();

        gridPane.add(firstNameLabel,0,0);
        gridPane.add(firstNameField,1,0);

        gridPane.add(lastNameLabel,0,1);
        gridPane.add(lastNameField,1,1);

        gridPane.add(phoneNumberLabel,0,2);
        gridPane.add(phoneNumberField,1,2);

        gridPane.add(addressLabel,0,3);
        gridPane.add(addressField,1,3);

        gridPane.add(saveButton,1,4);

        saveButton.setOnAction(e ->{
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String phoneNumber = phoneNumberField.getText();
            String address = addressField.getText();

            saveLabel.setText("Sparad medlem: " + firstName + " " + lastName + " | " + phoneNumber + " | " + address);

            firstNameField.clear();
            lastNameField.clear();
            phoneNumberField.clear();
            addressField.clear();
        });




        Label timeLabel = new Label("00:00:00"); //Tiden

        Button startButton = new Button("Start");
        Button stopButton = new Button("Stopp");
        Button resetButton = new Button("Reset");

        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            seconds++; timeLabel.setText(formatTime(seconds));
        }));
        timer.setCycleCount(Timeline.INDEFINITE);

        startButton.setOnAction(e -> timer.play());
        stopButton.setOnAction(e -> timer.stop());
        resetButton.setOnAction(e ->{
            seconds =0; timeLabel.setText("00:00:00");
            timer.stop();
        });

        HBox timerBox = new HBox(10, new Label("Tid: " ), timeLabel,startButton,stopButton,resetButton);

        VBox root = new VBox(15, gridPane, saveLabel, new Separator(), timerBox);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root,600,400);
        stage.setScene(scene);
        stage.setTitle("Medlemsformulär & tidtagarur");
        stage.show();
    }

    private String formatTime(int sec){
        int hours = sec / 3600;
        int minutes = (sec % 3600) / 60;
        int seconds = sec % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public static void main(String [] args){
        launch(args);
    }
}
