package gui.guiFahrrad;

import business.Fahrrad;
import business.FahrradModel;
import gui.guiFahrradgeschaeft.Fahrradcontrol;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.Observer;

public class guiFahrradview implements Observer{
	
	private FahrradModel frmodel;
	private guiFahrradconrol frcontrol;
	
	public guiFahrradview(FahrradModel frmodel,Stage primaryStage, guiFahrradconrol frcontrol) {


		this.frmodel = frmodel;
		this.frcontrol = frcontrol;
		Scene scene = new Scene(this.pane, 700, 340);
    	primaryStage.setScene(scene);
    	primaryStage.setTitle("Verwaltung eines Fahrradgeschaefts");
    	primaryStage.show();
    	this.initKomponenten();
		this.initListener();
		
		frmodel.addObserver(this);
	}
	
	
    private Pane pane     					= new  Pane();

	Font font = new Font("Arial", 24); 

    private Label lblAnzeige   	 	    	= new Label("Anzeige");

    private TextArea txtAnzeige  			= new TextArea();
    private Button btnAnzeige 		 		= new Button("Anzeige");
    private void initKomponenten(){
    lblAnzeige.setLayoutX(400);
	lblAnzeige.setLayoutY(40);
  	lblAnzeige.setFont(font);
   	lblAnzeige.setStyle("-fx-font-weight: bold;"); 
   	
   	pane.getChildren().addAll(lblAnzeige);
   
    txtAnzeige.setEditable(false);
 	txtAnzeige.setLayoutX(400);
	txtAnzeige.setLayoutY(90);
 	txtAnzeige.setPrefWidth(270);
	txtAnzeige.setPrefHeight(185);
   	pane.getChildren().add(txtAnzeige); 
   	
    btnAnzeige.setLayoutX(400);
    btnAnzeige.setLayoutY(290);
    pane.getChildren().addAll(btnAnzeige); 
}
    
    private void initListener() {
    	
    	 btnAnzeige.setOnAction(new EventHandler<ActionEvent>() {
		    	@Override
		        public void handle(ActionEvent e) {
		  
		            update();
		        } 
	   	    });
    	
    	
    	
    }

    private void zeigeFahrraederAn(){
    	  if (frmodel.getFahrraeder().size() > 0) {
              StringBuffer text = new StringBuffer();

              for (Fahrrad fahrrad : frmodel.getFahrraeder()) {
                  text.append(fahrrad.gibFahrradZurueck(' ') + "\n");
                  this.txtAnzeige.setText(text.toString());
              }
          } else {
              zeigeInformationsfensterAn("Bisher wurde1 keine Fahrrad aufgenommen!");
          }
    }    
   

    void zeigeInformationsfensterAn(String meldung){
    	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
    		"Information", meldung).zeigeMeldungsfensterAn();
    }	
    
    void zeigeFehlermeldungsfensterAn(String meldung){
       	new MeldungsfensterAnzeiger(AlertType.ERROR,
        	"Fehler", meldung).zeigeMeldungsfensterAn();
    }

	@Override
	public void update() {
		// TODO Auto-generated method stub
		 if (frmodel.getFahrraeder().size() > 0) {
             StringBuffer text = new StringBuffer();

             for (Fahrrad fahrrad : frmodel.getFahrraeder()) {
                 text.append(fahrrad.gibFahrradZurueck(' ') + "\n");
                 this.txtAnzeige.setText(text.toString());
             }
         } else {
             zeigeInformationsfensterAn("Bisher wurde1 keine Fahrrad aufgenommen!");
         }
	}




}
