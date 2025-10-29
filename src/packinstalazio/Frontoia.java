package packinstalazio;
/**
 * Frontoia klaseak frontoi instalazioa errepresentatzen du.
 * @author Iker Perez Anza
 * @version v1
 */
public class Frontoia extends Kanpokoak implements Atondu{

	private boolean estaldura;
	private double tamainaM2;
	
	public Frontoia(String izena) {
		this(izena, false);
	}
	
	public Frontoia(String izena, boolean estaldura) {
		super(izena);
		this.estaldura = estaldura;
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#Frontoia");
	}
	
	public double alokairuPrezioa() {
		if (this.estaldura) {
			return ((2*this.tamainaM2) + 20);
		} else {
			return (2*this.tamainaM2);
		}
	}
	
	public double atondu(int unitatePrezioa) {
		return (unitatePrezioa * this.tamainaM2);
	}
	
	public boolean getEstaldura() {
		return this.estaldura;
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Estaldura: " + this.estaldura);
		System.out.println("Tamaina (M2): " + this.tamainaM2);
		System.out.println("Alokairu prezioa: " + this.alokairuPrezioa());
	}
}