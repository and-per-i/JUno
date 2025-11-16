package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import controller.GameViewController;
import javafx.scene.image.Image;
import model.Carta.Colore;

public class Game {

	private int currentPlayer;

	private boolean giocoIniziato = false;

	private boolean isClockWise = true;

	private boolean haDettoUno = false;

	private Colore cambioColore;

	private model.Node nodo1;
	private model.Node nodo2;
	private model.Node nodo3;
	private model.Node nodo4;

	private model.Node nodoIniziale;

	private Mazzo mazzo;
	private ArrayList<Mano> mani = new ArrayList<>();

	private ArrayList<Carta> carteSulTavolo = new ArrayList<>();
	GameViewController gvc;

	/**
	 * Crea un nuovo mazzo,da le carte ai giocatori,crea la turnazione
	 */
	public Game() {
		mazzo = new Mazzo();
		setCurrentPlayer(0);

		for (int i = 0; i <= 3; i++) {
			Mano mano = new Mano();
			for (int j = 0; j < 7; j++) {

				mano.aggiungiCarta(mazzo.daiCarta());

			}

			mani.add(mano);
			/*
			 * listaGiocatori.addNode(0); listaGiocatori.addNode(1);
			 * listaGiocatori.addNode(2);
			 */

			nodo1 = new model.Node();
			nodo1.setData(0);

			nodo2 = new model.Node();
			nodo2.setData(1);

			nodo3 = new model.Node();
			nodo3.setData(2);

			nodo4 = new model.Node();
			nodo4.setData(3);

			nodo1.setLinkNext(nodo2);
			nodo1.setLinkPrev(nodo4);

			nodo2.setLinkNext(nodo3);
			nodo2.setLinkPrev(nodo1);

			nodo3.setLinkNext(nodo4);
			nodo3.setLinkPrev(nodo2);

			nodo4.setLinkNext(nodo1);
			nodo4.setLinkPrev(nodo3);

			nodoIniziale = nodo1;

			/*
			 * listaGiocatori2.insertAtPos(1, 1); listaGiocatori2.insertAtEnd(2);
			 * nodoIniziale = listaGiocatori2.start;
			 */

		}
	}

	public Carta start() {
		Carta cartaIniziale = mazzo.daiCarta();
		carteSulTavolo.add(cartaIniziale);
		return cartaIniziale;

	}

	public boolean isGameOver() {
		for (Mano mano : mani) {
			if (mano.isEmpty() || mazzo.carteRimaste() == false) {
				return true;

			}
		}
		return false;
	}
/**
 * Verifica se la combinazione di carte è valida
 * @param carta
 * @return
 */
	public boolean isCombinazioneValida(Carta carta)

	{
		System.out.println("carta sul tavolo " + carteSulTavolo.get(carteSulTavolo.size() - 1).getNumero()
				+ carteSulTavolo.get(carteSulTavolo.size() - 1).getColore().toString() + "carta colore "
				+ carta.getColore().toString());
		if (carta.getColore().getValColore() == 5)
			return true;
		if (carteSulTavolo.get(carteSulTavolo.size() - 1).getColore().getValColore() == 5)
			return true;
		else
			return (carteSulTavolo.get(carteSulTavolo.size() - 1).getNumero() == (carta.getNumero()) || carteSulTavolo
					.get(carteSulTavolo.size() - 1).getColore().getValColore() == carta.getColore().getValColore());

	}

	public boolean controllaTurno(int player) {
		if (player == getCurrentPlayer())
			return true;
		else
			return false;
	}

	public void togliCarta(Carta carta, int giocatore) {
		Mano manoDaCuiPrendere = mani.get(giocatore);
		Carta cartaDaMettereSulTavolo = manoDaCuiPrendere.togliCarta(carta);
		carteSulTavolo.add(cartaDaMettereSulTavolo);
	}

	public Carta daiCarta(int giocatore) {

		Carta cartaDaDare = mazzo.daiCarta();
		mani.get(giocatore).aggiungiCarta(cartaDaDare);
		return cartaDaDare;
	}

	public Mazzo getMazzo() {
		return this.mazzo;
	}

	public int getCurrentPlayer() {
		return currentPlayer;
	}

	public void setCurrentPlayer(int currentPlayer) {
		this.currentPlayer = currentPlayer;
	}

	public int getNextPlayer() {

		if (isClockWise) {

			nodoIniziale = nodoIniziale.next;

			return nodoIniziale.getData();
		}

		else {

			System.out.println("nodo precedente" + nodoIniziale.prev.getData());

			nodoIniziale = nodoIniziale.prev;

			return nodoIniziale.getData();
		}

	}

	public boolean isGiocoIniziato() {
		return giocoIniziato;
	}

	public void setGiocoIniziato(boolean giocoIniziato) {
		this.giocoIniziato = giocoIniziato;
	}

	public ArrayList<Mano> getMani() {
		return this.mani;
	}
/**
 * Gestisce le mosse dei giocatori governati dalla CPU
 * @param giocatore
 * @return
 */
	public boolean mossaAi(int giocatore) {

		for (int i = 0; i < getMani().get(giocatore).size(); i++) {
			Carta cartaDaVerificare = getMani().get(giocatore).get(i);
			if (isCombinazioneValida(cartaDaVerificare)) {
				System.out.println("l'avversario può fare una combinazione");
				togliCarta(cartaDaVerificare, giocatore);
				return true;
			}

		}
		System.out.println("l'avversario non ha carte da accoppiare");
		daiCarta(giocatore);
		return false;

	}

	public ArrayList<Carta> getCarteSulTavolo() {
		return this.carteSulTavolo;
	}

	public void setClockWise(boolean b) {
		this.isClockWise = b;
	}

	public boolean getClockWise() {
		return this.isClockWise;
	}

	public void setCambioColore(Colore colore) {
		this.cambioColore = colore;
	}

	public Colore getCambioColore() {
		return cambioColore;
	}

	public boolean haDettoUno() {
		return haDettoUno;
	}

	public void setHaDettoUno(boolean haDettoUno) {
		this.haDettoUno = haDettoUno;
	}

	/**
	 * Aggiorna i dati nel file di testo dopo che è terminato il gioco 
	 * @param nickname
	 */
	public void aggiornaDati(String nickname) {

		String line = null;
		try {
			BufferedReader bf1;

			bf1 = new BufferedReader(new FileReader("src/view_resources/database"));

			if (getMani().get(0).isEmpty())

			{
				StringBuilder testoPrima = new StringBuilder();
				StringBuilder testoDopo = new StringBuilder();

				while ((line = bf1.readLine()) != null)

				{
					testoPrima.append(line + "\n");

					if (line.equals("nickname: " + nickname)) {

						int partiteVinte = Integer.valueOf(bf1.readLine().substring(15).strip());
						String riga = bf1.readLine();

						int partiteGiocate = Integer.valueOf(bf1.readLine().substring(16).strip());
						String partiteVinteRiga = "partite vinte: " + (partiteVinte += 1);
						String partiteTotaliRiga = "partite giocate: " + (partiteGiocate += 1);

						BufferedWriter bf = new BufferedWriter(new FileWriter("src/view_resources/database"));

						bf.write(testoPrima + partiteVinteRiga + "\n" + riga + "\n" + partiteTotaliRiga);

						bf.close();

						break;

						// bf1.readLine();

						// break;

					}
				}

				while ((line = bf1.readLine()) != null)

				{
					testoDopo.append(line + "\n");

				}

				BufferedWriter bf = new BufferedWriter(new FileWriter("src/view_resources/database", true));

				bf.write(testoDopo.toString() + "\n");
				bf.close();
			}

			else {
				System.out.println(nickname);
				StringBuilder testoPrima = new StringBuilder();
				StringBuilder testoDopo = new StringBuilder();

				while ((line = bf1.readLine()) != null)

				{

					// testoPrima.concat(line);
					testoPrima.append(line + "\n");

					// stream.collect(Collectors.toMap(Function.identity(), ))
					// stream.forEach(s -> System.out.println(s));

					if (line.equals("nickname: " + nickname)) {
						// System.out.println("devo aggiornarlo");

						String riga = bf1.readLine();
						int partitePerse = Integer.valueOf(bf1.readLine().substring(15).strip());
						int partiteGiocate = Integer.valueOf(bf1.readLine().substring(16).strip());
						String partitePerseRiga = "partite perse: " + (partitePerse += 1);
						String partiteTotaliRiga = "partite giocate: " + (partiteGiocate += 1);

						BufferedWriter bf = new BufferedWriter(new FileWriter("src/view_resources/database"));

						bf.write(testoPrima + riga + "\n" + partitePerseRiga + "\n" + partiteTotaliRiga);

						bf.close();

						break;

					}
				}
				while ((line = bf1.readLine()) != null)

				{
					testoDopo.append(line + "\n");

				}

				BufferedWriter bf = new BufferedWriter(new FileWriter("src/view_resources/database", true));

				bf.write(testoDopo.toString() + "\n");
				bf.close();

			}

			bf1.close();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
