package packinstalazio;
/**
 * Kanpokoak klasea kanpoko instalazioak errepresentatzen ditu.
 * @author Iker Perez Anza
 * @version v1
 */
public abstract class Kanpokoak extends Instalazio implements Alokairu{

	protected int zeinUrteanEraiki;
	
	public Kanpokoak(String izena) {
		super(izena);
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#Kanpokoak");
	}
	
	protected int urteKopurua(int zeinUrteanEraiki) {
		return (2024 - zeinUrteanEraiki);
	}
	
	public void ordutegiaEguneratu(int irekiera, int itxiera) {
		if (itxiera <= irekiera) {
			System.out.print("Irekiera ordua itxiera baino txikiagoa izan behar da.");
		} else {
			if (this instanceof Frontoia && itxiera > 22) {
				System.out.print ("Frontoiaren kasuan, itxiera ordua ezin da 22 baino handiago izan.");
			} else {
				setIrekiera(irekiera);
				setItxiera(itxiera);
			}
		}
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Urte kopurua: " + this.urteKopurua(zeinUrteanEraiki));
	}

	public abstract double alokairuPrezioa();
}