package view;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class JunoButton extends Button {
		
	
	private final String FONT_PATH = "src/model_resources/kenvector_future.ttf";
 
	public JunoButton(String testo) {
		
 
		BackgroundImage bgImg = new BackgroundImage(new Image(getClass().getResourceAsStream("/model_resources/red_button11.png"), 190, 50, false, true),BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, null);
		
		setBackground(new Background(bgImg));
 
		setText(testo);
		setPrefHeight(50);
		setPrefWidth(190);
		setButtonFont();
		initialiseButtonListeners();
		
	}
	
	
	
	private void setButtonFont() {
		try {
			setFont(Font.loadFont(new FileInputStream(FONT_PATH), 25));
		} catch (FileNotFoundException e) {
			setFont(Font.font("Verdana", 25));
			System.out.println("Font not found or could not be loaded. Using default \"Verdana\"");
		}

	}
	
	

	
	
	
	
	private void initialiseButtonListeners()
	{
		
		
		setOnMouseEntered(x -> setEffect(new DropShadow(50, Color.RED)));
		setOnMouseExited(y -> setEffect(null));
		
		setOnMousePressed(new EventHandler<MouseEvent>()
		{

			@Override
			public void handle(MouseEvent event)
			{
				if (event.getButton().equals(MouseButton.PRIMARY)) 
				{
					BackgroundImage bgImg = new BackgroundImage(new Image(getClass().getResourceAsStream("/model_resources/red_button12.png"), 190, 50, false, true),BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, null);
					
					setBackground(new Background(bgImg));
				}
			}
		});
		
		
		
		
		setOnMouseReleased(new EventHandler<MouseEvent>()
		{

			@Override
			public void handle(MouseEvent event)
			{
				if (event.getButton().equals(MouseButton.PRIMARY)) 
				{
					BackgroundImage bgImg = new BackgroundImage(new Image(getClass().getResourceAsStream("/model_resources/red_button11.png"), 190, 50, false, true),BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, null);
					
					setBackground(new Background(bgImg));
				}
			}
		});
	}
	

	
	
	
}
