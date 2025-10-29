package packinstalazio;
/**
 * TenisPista klaseak tenis pista bat errepresentatzen du.
 * @author Iker Perez Anza
 * @version v1
 */
public class TenisPista extends Kanpokoak {

	private String pistaMota;
	
	public TenisPista(String izena, String pistaMota) {
		super(izena);
		
		try {
			setPistaMota(pistaMota);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}

	public String getPistaMota() {
		return pistaMota;
	}

	public void setPistaMota(String pistaMota) throws IllegalArgumentException{
		if (!pistaMota.equals("Belarra") && !pistaMota.equals("Buztina") && !pistaMota.equals("Gogorra")) {
			throw new IllegalArgumentException("Ez da existitzen " + pistaMota + " tenis pista. (Belarra, Buztina, Gogorra)");
		} else {	
			this.pistaMota = pistaMota;
		}
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#TenisPista");
	}
	
	public double alokairuPrezioa() {
		
		int alokairuPrezio = 0;
		
		if (this.pistaMota == "Belarra") {
			alokairuPrezio = 40;
		} else if (this.pistaMota == "Buztina") {
			alokairuPrezio = 30;
		} else if (this.pistaMota == "Gogorra") {
			alokairuPrezio = 20;
		}
		
		return alokairuPrezio;
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Pista mota: " + this.pistaMota);
		System.out.println("Alokairu prezioa: " + this.alokairuPrezioa());
	}

}
