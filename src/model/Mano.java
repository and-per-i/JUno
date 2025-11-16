package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Mano implements Iterable<Carta>
{

    private List<Carta> mano;
    
    public Mano()
    {
        this.mano = new ArrayList<>();
    }
    
    public void aggiungiCarta(Carta carta)
    {   
     
        mano.add(carta);
    }


    public Carta togliCarta(Carta carta)
    {   
        
    	mano.remove(carta);
    	return carta;
        
    }
    
    public boolean isEmpty()
    {
    	if( mano.size()== 0) return true;
    	return false;
    }
    
    
     
    public void stampa()
    {
    	for  (Carta carta : this.mano)
    		System.out.println(carta.toString());
      }

	@Override
	public Iterator<Carta> iterator() {
		
		return this.mano.iterator(); 
	}
	
	public int size()
	{
		return mano.size();
		
	}
	
	public Carta get(int i)
	{
		
		return mano.get(i);
		
	}

}