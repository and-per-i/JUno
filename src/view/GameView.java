package view;

 

import java.util.ArrayList;
import java.util.Random;

import controller.GameViewController;

 

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
  import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
 import javafx.scene.Scene;
 
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.effect.Effect;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.Carta;
import model.Carta.Colore;
import model.Game;
import model.Mano;
import model.Mazzo;

public class GameView {

	private BorderPane gamePane;
	private Scene gameScene;
	private Stage gameStage;

	private Stage menuStage;

 
	private TilePane tilePane;

	public TilePane getTilePane() {
		return tilePane;
	}

	private HBox box;

	public HBox getBox() {
		return box;
	}

	private Timeline timeline;

	private GameViewController gvc;
	
	private Stage finestraDialogo;
	
	String nickname;

	

	public GameView(String nickname) {
		
		this.nickname = nickname;
		
		gvc = new GameViewController(this);

		initializeStage();

	}
	

	private void initializeStage() {

		this.tilePane = creaTilePane();

		gamePane = new BorderPane();

		Button bottoneDaiCarta = new CartaBottone();
		bottoneDaiCarta.setText("Dai carta");
		bottoneDaiCarta.setMinSize(40, 40);
		bottoneDaiCarta.setId("Dai Carta");
		bottoneDaiCarta.setOnAction(gvc);

		Button cartaScoperta = creaBottoneCartaScoperta();

		Label cartaCoperta = creaBottoneCartaCoperta();

		box = new HBox(20);
		box.getChildren().addAll(cartaCoperta, cartaScoperta, bottoneDaiCarta);
		box.setAlignment(Pos.CENTER);

 	
		gamePane.setCenter(box);
		
		
		mostraLePrime7carte();
 
		gamePane.setBottom(tilePane);
		
		
		
		

		gameScene = new Scene(gamePane, 900, 600);

		gameStage = new Stage();
		gameStage.setTitle("Juno");

		gameStage.setScene(gameScene);
		 gameLoop2();

	}

	
	   
/**
 * Loop del gioco che gestisce la turnazione dei giocatori	    
 */
	    
	public void gameLoop2() {
		timeline = new Timeline();
		timeline.setCycleCount(Animation.INDEFINITE);

		Button bottoneUno = new Button("UNO !");
		box.getChildren().add(bottoneUno);

		KeyFrame keyFrame = new KeyFrame(Duration.seconds(1), ev -> {

			if (gvc.getCurrentPlayer() == 0 && !gvc.isGameOver()) {

 
				System.out.println("sono dentro la timeline e tocca a me");
				timeline.setCycleCount(timeline.getCycleCount() - 1);

				if (gvc.getMano().size() == 1 && !gvc.haDettoUno()) {

					if (bottoneUno.isPressed() || bottoneUno.isHover()) {
						gvc.setHaDettoUno(true);
						System.out.println("ho detto UNO");
					}

					if (!gvc.haDettoUno())
						tilePane.getChildren().add(creaBottoniPerCarte());

				}

				if (timeline.getCycleCount() % 10 == 0)

				{
					System.out.println("---------------fine turno----------------");

					gvc.setCurrentPlayer(gvc.getNextPlayer());

				}

			}

			gamePane.setLeft(creaTextGiocatori(1));
			gamePane.setRight(creaTextGiocatori(3));
			gamePane.setTop(creaTextGiocatori(2));
			
		});

		KeyFrame keyFrame2 = new KeyFrame(Duration.seconds(1), evt -> {

			if (gvc.getCurrentPlayer() == 1 && !gvc.isGameOver()) {

				System.out.println(timeline.getCycleCount());

				System.out.println("sono dentro la timeline dell'AI");
				timeline.setCycleCount(timeline.getCycleCount() - 1);

				if (timeline.getCycleCount() % 5 == 0) {
					if (gvc.mossaAi(1))
						mostraCarteAi();

					// se mossa AI è true display carta sul tavolo
					gvc.getMani().get(1).stampa();
					System.out.println("---------------fine turno Ai----------------");

					 
					{
						gvc.setCurrentPlayer(gvc.getNextPlayer());
					}

				 

					gamePane.setLeft(creaTextGiocatori(1));

				}
			}

		});
		
		
		KeyFrame keyFrame3 = new KeyFrame(Duration.seconds(1), evt -> {

			if (gvc.getCurrentPlayer() == 2 && !gvc.isGameOver()) {

				System.out.println(timeline.getCycleCount());

				System.out.println("sono dentro la timeline dell'AI 2");
				timeline.setCycleCount(timeline.getCycleCount() - 1);

				if (timeline.getCycleCount() % 5 == 0) {
					if (gvc.mossaAi(2))
						mostraCarteAi();

					// se mossa AI è true display carta sul tavolo
					gvc.getMani().get(2).stampa();
					System.out.println("---------------fine turno Ai----------------");

				 
					{
						gvc.setCurrentPlayer(gvc.getNextPlayer());
						
						gamePane.setLeft(creaTextGiocatori(2));

					}
				}}});
		

		KeyFrame keyFrame4 = new KeyFrame(Duration.seconds(1), ev -> {

			if (gvc.getCurrentPlayer() == 3 && !gvc.isGameOver()) {

				System.out.println(timeline.getCycleCount());

				System.out.println("sono dentro la timeline dell'AI 3");
				timeline.setCycleCount(timeline.getCycleCount() - 1);

				if (timeline.getCycleCount() % 5 == 0) {
					if (gvc.mossaAi(3))
						mostraCarteAi();

 					gvc.getMani().get(3).stampa();
					System.out.println("---------------fine turno Ai2----------------");
 
					{
						gvc.setCurrentPlayer(gvc.getNextPlayer());
					}

					 
				}

				gamePane.setRight(creaTextGiocatori(3));

			} else if (gvc.isGameOver()) {

				Stage window = new Stage();

				BorderPane layout = new BorderPane();

				Text text = new Text("IL GIOCO È FINITO");
				layout.setCenter(text);

				Scene scene = new Scene(layout, 400, 400);
				window.setScene(scene);
				window.show();
				
				 
				
				gvc.aggiornaDati(this.getNickname());

				System.out.println("----------il gioco è finito-----------");
				timeline.stop();
			}
		});

		timeline.getKeyFrames().addAll(keyFrame, keyFrame2, keyFrame3,keyFrame4);
		timeline.play();

	}

	public void createNewGame(Stage menuStage) {
		this.menuStage = menuStage;
		this.menuStage.hide();

		gameStage.show();

	}
	/**
	 * mostra le carte del giocatore 
	 */

	public void mostraLePrime7carte() {
		ArrayList<Button> carteDaMostrare = new ArrayList<>();
		for (Carta carta : gvc.getMano()) {

			Button cartaBottone = new CartaBottone(carta);

			cartaBottone.setId("carta");

			Image image = associaImmCarta(carta);

			BackgroundImage bImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
					BackgroundPosition.CENTER,
					new BackgroundSize(cartaBottone.getWidth(), cartaBottone.getHeight(), true, true, true, false));

			Background backGround = new Background(bImage);

			cartaBottone.setBackground(backGround);

			cartaBottone.setPrefWidth(70);
			cartaBottone.setPrefHeight(80);

			carteDaMostrare.add(cartaBottone);
			cartaBottone.setOnAction(gvc);

		}
		tilePane.getChildren().addAll(carteDaMostrare);
	}

	/**
	 * crea bottoni per le carte
	 * 
	 * @return
	 */
	public Button creaBottoniPerCarte() {

		Carta carta = gvc.daiCarta();

		Button cartaBottone = new CartaBottone(carta);

		Image image = associaImmCarta(carta);

		BackgroundImage bImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(cartaBottone.getWidth(), cartaBottone.getHeight(), true, true, true, false));

		Background backGround = new Background(bImage);

		cartaBottone.setBackground(backGround);

		cartaBottone.setPrefWidth(70);
		cartaBottone.setPrefHeight(80);

		cartaBottone.setId("carta");
		cartaBottone.setOnAction(gvc);

		return cartaBottone;

	}

	public TilePane creaTilePane() {
		TilePane tilepane = new TilePane();

		tilepane.setOrientation(Orientation.HORIZONTAL);
		tilepane.setTileAlignment(Pos.BOTTOM_CENTER);
		tilepane.setHgap(22);
		tilepane.setVgap(22);
		tilepane.setPrefColumns(14);
		tilepane.setPadding(new Insets(20));

		return tilepane;
	}

	public Button creaBottoneCartaScoperta() {

		Button cartaScoperta = new Button();
		cartaScoperta.setId("cartaScoperta");
		Carta carta = gvc.iniziaGioco();

		Button cartaBottone = new CartaBottone(carta);

		Image image = associaImmCarta(carta);

		BackgroundImage bImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(cartaScoperta.getWidth(), cartaScoperta.getHeight(), true, true, true, false));

		Background backGround = new Background(bImage);
		cartaScoperta.setBackground(backGround);
		cartaScoperta.setPrefWidth(70);
		cartaScoperta.setPrefHeight(80);

		return cartaScoperta;
	}

		public Label creaTextGiocatori(int giocatore) {
		Label labelGiocatore1 = new Label(
				"giocatore" + giocatore + "\n" + "carte rimaste giocatore  ->" + gvc.getMani().get(giocatore).size());
		labelGiocatore1.setStyle("-fx-border-color: black;");
		labelGiocatore1.setPadding(new Insets(20));
		if (gvc.getCurrentPlayer() == giocatore) {
			labelGiocatore1.setTextFill(Color.GREEN);
			final Effect glow = new Glow(1.0);
			labelGiocatore1.setEffect(glow);
			return labelGiocatore1;
		} else {
			labelGiocatore1.setTextFill(Color.RED);
			final Effect glow = new Glow(1.0);
			labelGiocatore1.setEffect(glow);
			return labelGiocatore1;
		}

	}

	public Label creaBottoneCartaCoperta() {
		Label bottoneCartaCoperta = new Label();

		Image image = new Image(getClass().getResourceAsStream("/resources/color_back.png"));

		BackgroundImage bImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER, new BackgroundSize(70, 80, true, true, true, false));

		Background backGround = new Background(bImage);
		bottoneCartaCoperta.setBackground(backGround);
		bottoneCartaCoperta.setPrefWidth(70);
		bottoneCartaCoperta.setPrefHeight(80);
		return bottoneCartaCoperta;

	}
/**
 * mostra le carte che i giocatori governati dalla CPU gettano sul tavolo
 */
	public void mostraCarteAi() {
		Carta CartaGettataAi = gvc.getCarteSulTavolo().get(gvc.getCarteSulTavolo().size() - 1);

		if (CartaGettataAi.getNumero() == 10) {
			creaBottoniPerCarte();
			creaBottoniPerCarte();

		}

		Label bottoneCartaAi = new Label();

		Image image = associaImmCarta(CartaGettataAi);

		BackgroundImage bImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				new BackgroundSize(bottoneCartaAi.getWidth(), bottoneCartaAi.getHeight(), true, true, true, false));

		Background backGround = new Background(bImage);

		bottoneCartaAi.setBackground(backGround);

		bottoneCartaAi.setPrefWidth(70);
		bottoneCartaAi.setPrefHeight(80);

		box.getChildren().set(1, bottoneCartaAi);

		if (CartaGettataAi.getNumero() == 10 && gvc.getMazzo().carteRimaste() && gvc.getNextPlayer() == 0) {

			System.out.println("AI ha gettato il +2");
			Button bottone1 = creaBottoniPerCarte();
			Button bottone2 = creaBottoniPerCarte();
			tilePane.getChildren().addAll(bottone1, bottone2);
			gvc.setHaDettoUno(false);

		}

		if (CartaGettataAi.getNumero() == 13 && gvc.getMazzo().carteRimaste() && gvc.getNextPlayer() == 0) {

			System.out.println("AI ha gettato il +4");
			Button bottone1 = creaBottoniPerCarte();
			Button bottone2 = creaBottoniPerCarte();
			Button bottone3 = creaBottoniPerCarte();
			Button bottone4 = creaBottoniPerCarte();
			tilePane.getChildren().addAll(bottone1, bottone2, bottone3, bottone4);
			gvc.setHaDettoUno(false);
		}

		if (CartaGettataAi.getNumero() == 10 && gvc.getMazzo().carteRimaste()) {
			int nextPLayer = gvc.getNextPlayer();
			gvc.daiCarta(nextPLayer);
			gvc.daiCarta(nextPLayer);
		}

		if (CartaGettataAi.getNumero() == 13 && gvc.getMazzo().carteRimaste()) {
			int nextPLayer = gvc.getNextPlayer();
			gvc.daiCarta(nextPLayer);
			gvc.daiCarta(nextPLayer);
			gvc.daiCarta(nextPLayer);
			gvc.daiCarta(nextPLayer);
		}

		if (CartaGettataAi.getNumero() == 11) {
			gvc.setCurrentPlayer(gvc.getNextPlayer());

		}

		if (CartaGettataAi.getNumero() == 12) {
			gvc.setClockWise(!gvc.getClockWise());
			// gioco.setCurrentPlayer(gioco.getNextPlayer());
		}

		if (CartaGettataAi.getNumero() == 14 || CartaGettataAi.getNumero() == 13) {
			// rand int tra 1,4
			Random random = new Random();
			int valoreRandom = random.nextInt(5);
			for (Colore c : Colore.values()) {

				if (c.getValColore() == valoreRandom) {
					CartaGettataAi.setColore(c);

					Stage window = new Stage();

					window.setTitle("Cambio colore");

					BorderPane layout = new BorderPane();

					Text text = new Text("il colore è " + c.toString());
					layout.setCenter(text);

					Scene scene = new Scene(layout, 400, 400);
					window.setScene(scene);
					window.show();

					Timeline tl = new Timeline();

					timeline.setCycleCount(1);

					KeyFrame kf = new KeyFrame(Duration.seconds(2), evt -> {
						window.close();
					});

					tl.getKeyFrames().add(kf);
					tl.play();

					break;

				}

			}

		}

	}
/**
 * genera una finestra di dialogo per scegliere il colore dopo che si è buttata la carta speciale
 * @param carta
 */
	public void cambiaColoreDialog(Carta carta) {
 		timeline.pause();
		System.out.println("ho gettato un cambio colore");
		
		
		
		finestraDialogo  = new Stage();
		finestraDialogo.setTitle("Cambio colore");
 
		HBox layout = new HBox();
		layout.setSpacing(10);
		layout.setAlignment(Pos.CENTER);

		Scene scene = new Scene(layout, 400, 400);
		finestraDialogo.setScene(scene);
		finestraDialogo.show();

 
		 CartaBottone rosso = new CartaBottone();
		 rosso.setId("rosso");
		 rosso.setOnAction(gvc);
		 rosso.setText("rosso");
		 
		 
		 CartaBottone verde = new CartaBottone();
		 verde.setId("verde");
		 verde.setOnAction(gvc);
		 verde.setText("verde");

		 
		 CartaBottone viola = new CartaBottone();
		 viola.setId("viola");
		 viola.setOnAction(gvc);
		 viola.setText("viola");

		 
		 
		 CartaBottone giallo = new CartaBottone();
		 giallo.setId("giallo");
		 giallo.setOnAction(gvc);
		 giallo.setText("giallo");
		 


		
		
		
		CartaBottone bottone = new CartaBottone();
		bottone.setId("Conferma chiusura");
		bottone.setText("Conferma");
		bottone.setOnAction(gvc);
		
		layout.getChildren().addAll(rosso,verde,viola,giallo,bottone );


	}
	

	 

	public Image associaImmCarta(Carta carta) {

		Image image = new Image(getClass()
				.getResourceAsStream("/resources/color_" + carta.getColore() + "_" + carta.getNumero() + ".png"));

		return image;

	}
	
	
	public void timelineRestart()
	{
		timeline.play();
	}
	
	 
	
	public Stage getFinestraDialogo()
	{
		return finestraDialogo;
	}
	
	public String getNickname() {
		return nickname;
	}

	 
	

}
