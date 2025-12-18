package csvtxtimport;

import java.io.IOException;

//Product Abstract
public abstract class ReaderProductEsmaeil {

	public abstract String[] leseAusDatei() throws IOException;

	public abstract void schliesseDatei() throws IOException;

	
	
}
