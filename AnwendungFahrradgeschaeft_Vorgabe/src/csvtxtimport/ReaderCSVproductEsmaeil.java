package csvtxtimport;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//A
public class ReaderCSVproductEsmaeil extends ReaderProductEsmaeil {

	public BufferedReader br;

	@Override
	public String[] leseAusDatei() throws IOException {

		br = new BufferedReader(new FileReader("Fahrrad.csv"));

		String[] zeile = br.readLine().split(";");

		return zeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		// TODO Auto-generated method stub
		br.close();
	}

}
