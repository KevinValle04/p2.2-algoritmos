package solitaire;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainSolitaire extends Application {

    @Override
    public void start(Stage primaryStage) {
        SolitaireGUI gui = new SolitaireGUI();
        gui.iniciar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
