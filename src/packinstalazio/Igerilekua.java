package packinstalazio;
/**
 * Igerilekua klaseak barne instalazio bezala igerileku bat errepresentatzen du.
 * @author Iker Perez Anza
 * @version v1
 */
public class Igerilekua extends Barnekoak{
	
	private double kloroKantitate;
	
	public Igerilekua(String izena) {
		super(izena);
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#Igerilekua");
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Kloro kantitatea: " + this.kloroKantitate);
	}
}

