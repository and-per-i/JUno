package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Carta.Colore;


public class Mazzo 
{
    List<Carta> mazzo; 
 
 
     public Mazzo()
    {   
    	
    	mazzo = new ArrayList<>();
        // crea 40 carte  
    	
         
        for(int i = 0;i<=12;i++)  
          {
                mazzo.add(new Carta(i, Colore.red));
                mazzo.add(new Carta(i, Colore.yellow));
                mazzo.add(new Carta(i, Colore.green));
                mazzo.add(new Carta(i, Colore.purple));
                
               
                

           }
        mazzo.add(new Carta(13, Colore.white));
        mazzo.add(new Carta(13, Colore.white));
        mazzo.add(new Carta(13, Colore.white));
        mazzo.add(new Carta(13, Colore.white));
        
        mazzo.add(new Carta(14, Colore.white));
        mazzo.add(new Carta(14, Colore.white));
        mazzo.add(new Carta(14, Colore.white));
        mazzo.add(new Carta(14, Colore.white));



           mischiaMazzo();


    }

    public Carta daiCarta()
    {   
        if (mazzo.size() != 0)
        {
            Carta carta = mazzo.get(0);
            mazzo.remove(0);
            return carta;
        }
        System.out.print("Non ci sono più carte");
		return null;
        
    }

    public void mischiaMazzo()
    {
        Collections.shuffle(mazzo);
    }

    
    public boolean carteRimaste()
    {	
        if (mazzo.size() != 0) return true;
        return false;
    }





}
