package gui.guiFahrradgeschaeft;

import java.io.IOException;

import business.Fahrrad;
import business.FahrradModel;
import javafx.stage.Stage;

public class Fahrradcontrol {
	
	private FahrradModel frmodel;	
	private Fahrradview frview;
	
	
	public Fahrradcontrol(Stage st) {

		this.frmodel = FahrradModel.getInstance();
		this.frview = new Fahrradview(frmodel, st,this );
		
		
	}
	
	
	 void nehmeFahrradAuf(){
	    	try{ 
	    		frmodel.addFahrrad((new Fahrrad(	frview.getTxtName().getText(), 
		    			frview.getTxtRahmennummer().getText(),
		    			frview.getTxtFahrradtyp().getText(),
		    			frview.getTxtDamenHerrenKinder().getText().charAt(0),
		    			frview.getTxtGroessen().getText().split(";"))));
	    		
	    	
	    		//frview.zeigeInformationsfensterAn("Das Fahrrad wurde aufgenommen!");
	    		frmodel.notifyObserver();
	       	}
	       	catch(Exception exc){
	       		frview.zeigeFehlermeldungsfensterAn(exc.getMessage());
	     	}
	    }
	 
	 void schreibeFahrradInCsvDatei() {
	        try {
	        	frmodel.schreibeFahrraederInCsvDatei();
	        	frview.zeigeInformationsfensterAn("Die Fahrradsdaten wurden gespeichert!");
	        } catch (IOException exc) {
	        	frview.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
	        } catch (Exception exc) {
	        	frview.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
	        }
	    }

	    void leseAusDatei(String typ) {
	        try {
	            if ("csv".equals(typ)) {
	            	frmodel.leseFahrraederAusDatei(typ);
	                frview.zeigeInformationsfensterAn("Der Fahrradsdaten wurde gelesen!");
	            }
	            else if ("txt".equals(typ)) {
	            	 
		            	frmodel.leseFahrraederAusDatei(typ);
		                frview.zeigeInformationsfensterAn("Der Fahrradsdaten wurde gelesen!");
	            }
	            else {
	            	frview.zeigeInformationsfensterAn("Noch nicht implementiert!");
	            }
	        } catch (IOException exc) {
	        	frview.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
	        } catch (Exception exc) {
	        	frview.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
	        }
	    }
	    
	    
}
