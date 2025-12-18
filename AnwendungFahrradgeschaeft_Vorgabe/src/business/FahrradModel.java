package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import csvtxtimport.ReaderTXTCSVcreatorEsmaeil;
import csvtxtimport.ReadeCreatorEsmaeil;
import csvtxtimport.ReaderProductEsmaeil;
import ownUtil.Observable;
import ownUtil.Observer;

public class FahrradModel implements Observable {

    // Java 5: mehrere Objekte speichern
    private ArrayList<Fahrrad> fahrraeder = new ArrayList<>();

    // Observer
    private Vector<Observer> observers = new Vector<>();

    // Singleton
    private static FahrradModel instance;

    private FahrradModel() {
    }

    public static FahrradModel getInstance() {
        if (instance == null) {
            instance = new FahrradModel();
        }
        return instance;
    }


    public ArrayList<Fahrrad> getFahrraeder() {
        return fahrraeder;
    }

    // add statt set (Praktikum!)
    public void addFahrrad(Fahrrad f) {
        this.fahrraeder.add(f);
        notifyObserver();
    }

    // CSV / TXT Import (Factory)
    public void leseFahrraederAusDatei(String typ) throws IOException {

        ReadeCreatorEsmaeil creator = new ReaderTXTCSVcreatorEsmaeil();
        ReaderProductEsmaeil reader = creator.factorymethod(typ);

        String[] zeile = reader.leseAusDatei();

        this.fahrraeder.add(
            new Fahrrad(
                zeile[0],
                zeile[1],
                zeile[2],
                zeile[3].charAt(0),
                zeile[4].split("_")
            )
        );

        reader.schliesseDatei();
        notifyObserver();
    }

    // CSV Export: ALLE Fahrr�der (for-each!)
    public void schreibeFahrraederInCsvDatei() throws IOException {

        BufferedWriter aus = new BufferedWriter(
            new FileWriter("FahrraederAusgabe.csv", true)
        );

        for (Fahrrad f : fahrraeder) {
            aus.write(f.gibFahrradZurueck(';'));
        }

        aus.close();
    }

    // Observer-Pattern
    @Override
    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    @Override
    public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    @Override
    public void notifyObserver() {
        for (Observer o : observers) {
            o.update();
        }
    }
}
