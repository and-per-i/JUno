package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
 
import view.FinestraView;
import view.GameView;

public class FinestraViewController implements EventHandler<ActionEvent> {

	private FinestraView fv;

	public FinestraViewController(FinestraView fv) {
		this.fv = fv;

	}
/**
 * Metodo che prende un actionEvent,ne prende la fonte con getSource() e seconda del suo id svolge un'azione
 */
	@Override
	public void handle(ActionEvent event) {

		Button temp = (Button) event.getSource();

		switch (temp.getId()) {
		case "Play":
			fv.getTestSubScene().moveSubScene();
			break;

		case "Esci":
			fv.getMainStage().close();
			event.consume();

			break;

		case "START":

			new GameView(fv.getTextField().getText()).createNewGame(fv.getMainStage());

			break;
			//qui gestisco il login dell'utente in file text
		case "sign in":
			try {

				String line = null;

				BufferedReader bf1 = new BufferedReader(new FileReader("src/view_resources/database"));

				BufferedWriter bf = new BufferedWriter(new FileWriter("src/view_resources/database", true));

				String nick = fv.getTextField().getText();

				try {

					while ((line = bf1.readLine()) != null)

					{
						if (line.equals("nickname: " + nick)) {
							System.out.println("c'è");

							break;
						}

					}

					if (line == null) {

						bf.newLine();
						bf.write("nickname: " + nick);
						bf.newLine();

						bf.write("partite vinte: " + 0);
						bf.newLine();

						bf.write("partite perse: " + 0);
						bf.newLine();

						bf.write("partite giocate: " + 0);

						bf.newLine();
						bf.close();
					}

					// GameView.nickname = nick;

					bf1.close();

				} catch (IOException e) {
					e.printStackTrace();
				}

			}

			catch (IOException e) {
				e.printStackTrace();
				event.consume();
				break;

			}
			;

		}

	}

}