package model;

public class Carta {
	public enum Colore {
		red(1), purple(2), yellow(3), green(4), white(5);

		private int valColore;

		Colore(int valColore) {
			this.valColore = valColore;
		}

		public int getValColore() {
			return valColore;
		}
	}

	private int numero;
	private Colore colore;

	public Carta(int numero, Colore colore) {
		this.numero = numero;
		this.colore = colore;
	}

	public Carta(Colore colore) {
		this.colore = colore;
	}

	public int getNumero() {
		return this.numero;
	}

	public Colore getColore() {
		return this.colore;
	}

	@Override
	public String toString() {
		return this.getNumero() + " " + this.getColore().toString();
	}

	public void setColore(Colore colore) {
		this.colore = colore;
	}

}