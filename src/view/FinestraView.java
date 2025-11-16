package view;

import java.io.BufferedReader; 
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import controller.FinestraViewController;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.text.Font;
import javafx.stage.Stage;
 
public class FinestraView {

	public static final int WIDTH = 800;
	public static final int HEIGHT = 650;

	private AnchorPane mainPane;
	private Scene mainScene;
	private Stage mainStage;

	private JunoSubScene testSubScene;

	private FinestraViewController fvc;
	
	private TextField textField;




	List<JunoButton> menuButtons;

	public FinestraView() {

		fvc = new FinestraViewController(this);
		menuButtons = new ArrayList<>();
		mainPane = new AnchorPane();
		mainScene = new Scene(mainPane, WIDTH, HEIGHT);

		mainStage = new Stage();
		mainStage.setScene(mainScene);
		createButton();
		createSubScenes();
		createBackground();
		createLogo();

	}

	public Stage getMainStage() {
		return mainStage;
	}

	public JunoSubScene getTestSubScene() {
		return testSubScene;
	}

	private void createSubScenes() {

		testSubScene = new JunoSubScene();
		mainPane.getChildren().add(testSubScene);

		 testSubScene.getPane().getChildren().add(creaAnchorPane());

		testSubScene.getPane().getChildren().add(createStartButton());

	}

 	private void createButton() {

		JunoButton button = new JunoButton("Play");
		button.setOnAction(fvc);
		button.setId("Play");
		addButtons(button);

		JunoButton button3 = new JunoButton("Esci");
		button3.setOnAction(fvc);
		button3.setId("Esci");

		addButtons(button3);

	}

	private void addButtons(JunoButton button) {
		button.setLayoutX(80);
		button.setLayoutY(menuButtons.size() * 100 + 100);
		menuButtons.add(button);
		mainPane.getChildren().add(button);

	}

	private JunoButton createStartButton() {
		JunoButton startButton = new JunoButton("START");
		startButton.setLayoutX(80);
		startButton.setLayoutY(300);

		startButton.setOnAction(fvc);
		startButton.setId("START");
		return startButton;

	}

	private void createBackground() {

		BackgroundImage bgImg = new BackgroundImage(
				new Image(getClass().getResourceAsStream("/model_resources/uno_background.jpeg"), 1000, 695, false,
						true),
				BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, BackgroundPosition.DEFAULT, null);

		mainPane.setBackground(new Background(bgImg));

	}

	 public AnchorPane creaAnchorPane() 
	 { 
		 AnchorPane anchor = new AnchorPane();
//			grid.setAlignment(Pos.CENTER);
//	 		grid.setHgap(2);
//			grid.setPadding(new Insets(5));
	 		
			Label nome = new Label("nickname");
			try {
				nome.setFont(Font.loadFont(new FileInputStream("src/model_resources/kenvector_future.ttf"), 17));
			} catch (FileNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			nome.setLayoutX(50);
			nome.setLayoutY(60);
	 		anchor.getChildren().add(nome);
	 		
	 		textField = new TextField();
	 		textField.setLayoutX(170);
	 		textField.setLayoutY(60);
	 		anchor.getChildren().add(textField);
	 		
	 		
	 		  JunoButton buttonSignIn = new JunoButton("sign in");
	 		  buttonSignIn.setId("sign in");
	 		  buttonSignIn.setOnAction(fvc);
	 		 //JunoButton buttonSignIn = new JunoButton("sign in");

	 		buttonSignIn.setLayoutX(80);
	 		buttonSignIn.setLayoutY(200);
	 		anchor.getChildren().add(buttonSignIn);
	 		
	 		 
	 		
	 		
	 		 

				

			return anchor;
		}
	 

	private void createLogo() {
		Image image = new Image(getClass().getResourceAsStream("/model_resources/logo.png"));
		ImageView logo = new ImageView(image);

		logo.setLayoutX(120);
		logo.setLayoutY(10);

		mainPane.getChildren().add(logo);

	}
	
	 
	public TextField getTextField() {
		return textField;
	}

 

}
