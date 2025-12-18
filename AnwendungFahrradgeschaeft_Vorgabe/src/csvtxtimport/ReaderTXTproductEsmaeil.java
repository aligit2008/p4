package csvtxtimport;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//B
public class ReaderTXTproductEsmaeil extends ReaderProductEsmaeil {

	BufferedReader br;

	@Override
	public String[] leseAusDatei() throws IOException {

		br = new BufferedReader(new FileReader("Fahrrad.txt"));

		String[] ergebnisZeile = new String[5];
		String zeile = br.readLine();
		int i = 0;
		while (i < ergebnisZeile.length) {
			ergebnisZeile[i] = zeile;
			zeile = br.readLine();
			i++;

		}
		return ergebnisZeile;
	}

	@Override
	public void schliesseDatei() throws IOException {

		br.close();
	}

}
