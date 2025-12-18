package csvtxtimport;

public class ReaderTXTCSVcreatorEsmaeil extends ReadeCreatorEsmaeil {
//AB
	@Override
	public ReaderProductEsmaeil factorymethod(String typ) {
		if ("csv".equals(typ)) {
			return new ReaderCSVproductEsmaeil();
		} else {
			return new ReaderTXTproductEsmaeil();
		}

	}
}
