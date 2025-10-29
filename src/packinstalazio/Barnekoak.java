package packinstalazio;
/**
 * Barnekoak klasea barneko instalazioak errepresentatzen ditu.
 * @author Iker Perez Anza
 * @version v1
 */
public abstract class Barnekoak extends Instalazio implements Alokairu{

	protected double luzera;
	protected double zabalera;
	
	public Barnekoak(String izena) {
		super(izena);
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#Barnekoak");
	}
	
	public double alokairuPrezioa() {
		return 40;
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Luzera: " + this.luzera);
		System.out.println("Zabalera: " + this.zabalera);
		System.out.println("Alokairu prezioa: " + this.alokairuPrezioa());
	}
}
