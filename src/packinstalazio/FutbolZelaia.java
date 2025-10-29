package packinstalazio;
/**
 * FutbolZelaia klaseak kanpo instalazio futbol zelaia errepresentatzen du.
 * @author Iker Perez Anza
 * @version v1
 */
public class FutbolZelaia extends Kanpokoak {

	private boolean harmailak;
	
	public FutbolZelaia(String izena) {
		super(izena);
		this.harmailak = false;
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#FutbolZelaia");
	}
	
	public double alokairuPrezioa() {
		return ((40 - urteKopurua(super.zeinUrteanEraiki))*3);
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Harmailak: " + this.harmailak);
		System.out.println("Alokairu prezioa: " + this.alokairuPrezioa());
	}
}
