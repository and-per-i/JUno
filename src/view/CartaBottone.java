package view;

import javafx.scene.control.Button;
import model.Carta;

public class CartaBottone extends Button {
	
	private Carta carta;
	
	public CartaBottone(Carta carta)
	{
		this.carta = carta;
	}
	
	public CartaBottone( )
	{
		 
	}
	
	
	public Carta getCartaAssociata()
	{
		return this.carta;
	}
	
}
