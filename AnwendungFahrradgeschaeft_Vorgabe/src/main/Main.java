package main;

import gui.guiFahrrad.guiFahrradconrol;
import gui.guiFahrradgeschaeft.Fahrradcontrol;
import gui.guiFahrradgeschaeft.FahrradgeschaeftAnwendungssystem;
import javafx.application.Application;
import javafx.stage.Stage;
import sun.launcher.resources.launcher;

public class Main extends Application {

	public void start(Stage primaryStage) {
		new Fahrradcontrol(primaryStage);
		
		Stage d = new Stage();
		new guiFahrradconrol(d);
	}

	public static void main(String[] args) {
		launch(args);

	}
}
