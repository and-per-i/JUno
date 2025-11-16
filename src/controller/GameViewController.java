package controller;

import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import model.Carta;
import model.Game;
import model.Mano;
import model.Mazzo;
import model.Carta.Colore;
import view.CartaBottone;
import view.GameView;

public class GameViewController implements EventHandler<ActionEvent> {

	GameView gameView;
	Game gioco = new Game();

	public GameViewController(GameView gameView) {
		this.gameView = gameView;

	}
/**
 * Meto do che tramite il getSource trova la fonte dell Event e guardando il suo Id decide quale azione compiere
 */
	@Override
	public void handle(ActionEvent event) {

		CartaBottone temp = (CartaBottone) event.getSource();

		System.out.println(temp.getId());
		Carta carta = temp.getCartaAssociata();

		//gestisce il bottone carta
		if (temp.getId().equals("carta")) {

			if (gioco.isCombinazioneValida(carta) && gioco.controllaTurno(0))

			{

				// carte speciali
				if (carta.getNumero() == 10 && gioco.getMazzo().carteRimaste()) {
					int nextPLayer = gioco.getNextPlayer();
					gioco.daiCarta(nextPLayer);
					gioco.daiCarta(nextPLayer);

				}

				if (carta.getNumero() == 13 && gioco.getMazzo().carteRimaste()) {
					int nextPLayer = gioco.getNextPlayer();
					gioco.daiCarta(nextPLayer);
					gioco.daiCarta(nextPLayer);
					gioco.daiCarta(nextPLayer);
					gioco.daiCarta(nextPLayer);
					// new CambiaColoreDialogView(carta);
					gameView.cambiaColoreDialog(carta);
				}
				if (carta.getNumero() == 14) {
					System.out.println("ho gettato un cambio colore");
					// new CambiaColoreDialogView(carta);
					gameView.cambiaColoreDialog(carta);

					// carta.setColore(coloreDaCambiare);

				}

				if (carta.getNumero() == 11) {
					gioco.setCurrentPlayer(gioco.getNextPlayer());

				}
				if (carta.getNumero() == 12) {
					gioco.setClockWise(!gioco.getClockWise());
					// gioco.setCurrentPlayer(gioco.getNextPlayer());

				}

				gioco.togliCarta(carta, 0);
				gameView.getTilePane().getChildren().remove(temp);
				gameView.getBox().getChildren().set(1, temp);

				gioco.setCurrentPlayer(gioco.getNextPlayer());

			}

		}

		if (temp.getId().equals("rosso")) {

			System.out.println("ritorno rosso");
			gioco.setCambioColore(Colore.red);

			Colore coloreDaCambiare = gioco.getCambioColore();
			gioco.getCarteSulTavolo().get(gioco.getCarteSulTavolo().size() - 1).setColore(coloreDaCambiare);

		}

		if (temp.getId().equals("verde")) {

			System.out.println("ritorno verde");
			gioco.setCambioColore(Colore.green);

			Colore coloreDaCambiare = gioco.getCambioColore();
			gioco.getCarteSulTavolo().get(gioco.getCarteSulTavolo().size() - 1).setColore(coloreDaCambiare);

		}

		if (temp.getId().equals("viola")) {

			System.out.println("ritorno viola");
			gioco.setCambioColore(Colore.purple);

			Colore coloreDaCambiare = gioco.getCambioColore();

			gioco.getCarteSulTavolo().get(gioco.getCarteSulTavolo().size() - 1).setColore(coloreDaCambiare);

		}

		if (temp.getId().equals("giallo")) {

			System.out.println("ritorno giallo");
			gioco.setCambioColore(Colore.yellow);

			Colore coloreDaCambiare = gioco.getCambioColore();
			gioco.getCarteSulTavolo().get(gioco.getCarteSulTavolo().size() - 1).setColore(coloreDaCambiare);

			gameView.timelineRestart();
		}

		if (temp.getId().equals("Conferma chiusura")) {
			System.out.println("-----------------------------------------------");

			gameView.getFinestraDialogo().close();
			gameView.timelineRestart();
		}

		if (temp.getId().equals("Dai Carta")) {

			if (gioco.getMazzo().carteRimaste() && gioco.controllaTurno(0)) {
				System.out.println("controllo turno" + gioco.getCurrentPlayer());

				if (gioco.isGiocoIniziato()) {
					gioco.setCurrentPlayer(gioco.getNextPlayer());
					System.out.println("il turno è di " + gioco.getCurrentPlayer());
				}
				gioco.setCurrentPlayer(gioco.getNextPlayer());

				Button bottone = gameView.creaBottoniPerCarte();
				gameView.getTilePane().getChildren().add(bottone);
				gioco.setHaDettoUno(false);

			}

		}
	}
	
	
//metodi per parlare con il model 
	public Carta daiCarta() {
		return gioco.daiCarta(0);
	}

	public Carta daiCarta(int giocatore) {
		return gioco.daiCarta(giocatore);
	}

	public Mano getMano() {
		return gioco.getMani().get(0);
	}

	public ArrayList<Mano> getMani() {
		return gioco.getMani();
	}

	public Carta iniziaGioco() {
		return gioco.start();
	}

	public boolean isGameOver() {
		return gioco.isGameOver();
	}

	public int getCurrentPlayer() {
		return gioco.getCurrentPlayer();
	}

	public void setCurrentPlayer(int currentPlayer) {
		gioco.setCurrentPlayer(currentPlayer);
	}

	public int getNextPlayer() {
		return gioco.getNextPlayer();
	}

	public boolean haDettoUno() {
		return gioco.haDettoUno();
	}

	public void setHaDettoUno(boolean b) {
		gioco.setHaDettoUno(b);
	}

	public boolean mossaAi(int giocatore) {
		return gioco.mossaAi(giocatore);
	}

	public ArrayList<Carta> getCarteSulTavolo() {
		return gioco.getCarteSulTavolo();
	}

	public Mazzo getMazzo() {
		return gioco.getMazzo();
	}

	public boolean getClockWise() {
		return gioco.getClockWise();
	}

	public void setClockWise(boolean b) {
		gioco.setClockWise(b);
	}

	public void setCambioColore(Colore colore) {
		gioco.setCambioColore(colore);
		;
	}

	public Colore getCambioColore() {
		return gioco.getCambioColore();
	}

	public void aggiornaDati(String nickname) {
		gioco.aggiornaDati(nickname);
	}

}
