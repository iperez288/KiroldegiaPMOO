package packinstalazio;
/**
 * SaskibaloiZelaia klaseak saski baloi zelai bat errepresentatzen du.
 * @author Iker Perez Anza
 * @version v1
 */
public class SaskibaloiZelaia extends Barnekoak implements Alokairu{
	
	private boolean markadorea;
	
	public SaskibaloiZelaia(String izena) {
		super(izena);
	}

	public boolean isMarkadorea() {
		return markadorea;
	}

	public void setMarkadorea(boolean markadorea) {
		this.markadorea = markadorea;
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#SaskibaloiZelaia");
	}
	
	public double alokairuPrezioa() {
		int alokairuPrezioa = 10;
		if (this.markadorea == true) {
			alokairuPrezioa = alokairuPrezioa + 10;
		}
		return alokairuPrezioa;
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Markadorea: " + this.markadorea);
		System.out.println("Alokairu prezioa: " + this.alokairuPrezioa());
	}
}