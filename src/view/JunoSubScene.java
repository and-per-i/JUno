package view;


import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.scene.SubScene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class JunoSubScene extends SubScene{

	private boolean isHidden;
	
	
	public JunoSubScene() {
		super(new AnchorPane(), 400, 400);
		// TODO Auto-generated constructor stub
		
		
		setLayoutX(350);
		setLayoutY(40);
		
		BackgroundFill myBF = new BackgroundFill(Color.BLUEVIOLET, new CornerRadii(1),
		         new Insets(0.0,0.0,0.0,0.0));
		 AnchorPane root2 = (AnchorPane) this.getRoot();
		 root2.setBackground(new Background(myBF));
	}
	
	
	
	public void moveSubScene()
	{
		TranslateTransition transition = new TranslateTransition();
		transition.setDuration(Duration.seconds(0.5));
		transition.setNode(this);
		
		if(isHidden) {
			transition.setToX(20);
			isHidden = false;
			}
		else {
			transition.setToX(4000); 
			isHidden = true;
		}
		
		transition.play();
	}
	
	
	public AnchorPane getPane()
	{
		return (AnchorPane) this.getRoot();
	}
	
	
}
