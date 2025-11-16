package application;

import controller.FinestraViewController;
import javafx.application.Application;
import javafx.stage.Stage;
import view.FinestraView;

public class JUno extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {

			FinestraView manager = new FinestraView();

			FinestraViewController fvc = new FinestraViewController(manager);

			primaryStage = manager.getMainStage();
			primaryStage.show();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {

		launch(args);

	}
}
