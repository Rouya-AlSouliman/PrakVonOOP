package business;

import java.io.BufferedReader;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsAlSouliman.ConcreteCSVCreator;
import fileCreatorsAlSouliman.ConcreteTXTCreator;

import fileCreatorsAlSouliman.CreatorAlSouliman;
import fileCreatorsAlSouliman.ProductAlSouliman;

public class SportvereinModel {
	
	
	private Sportverein sportverein;

	public Sportverein getSportverein() {
		return sportverein;
	}

	public void setSportverein(Sportverein sportverein) {
		this.sportverein = sportverein;
	}
	
	
	 public void leseAusDatei(String typ) throws IOException{
		 
		 
		 CreatorAlSouliman creator=null;
		 if(typ.equals("csv")) {
			 creator= new ConcreteCSVCreator();
		 }
		 else {
			 creator=new ConcreteTXTCreator();
		 }
		 ProductAlSouliman product=creator.factoryMethode();
		 
	      			String[] zeile = product.leseAusDatei();
	      			this.sportverein = new Sportverein(zeile[0], 
	      				zeile[1], 
	      				Integer.parseInt(zeile[2]), 
	      				Integer.parseInt(zeile[3]), 
	      				zeile[4].split("_"));
	      				product.schliessDatei();
	      	  
		}
	 
			
		public void schreibeSportvereineInCsvDatei() throws IOException{
		
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("SportvereineAusgabe.csv", true));
				aus.write(sportverein.gibSportvereinZurueck(';'));
				aus.close();
	   	
			
		}

		
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
