package packinstalazio;
/**
 * PadelPista klaseak barne instalazio bezala padel pistak errepresentatzen ditu.
 * @author Iker Perez Anza
 * @version v1
 */
public class PadelPista extends Barnekoak implements Atondu{

	private String paretenKolore;
	
	public PadelPista(String izena) {
		super(izena);
	}
	
	public String inheritancePath(){
		return (super.inheritancePath() + "#PadelPista");
	}
	
	public double atondu(int unitatePrezioa) {
		return (this.zabalera * unitatePrezioa);
	}
	
	public void erakutsiInstalazioak() {
		super.erakutsiInstalazioak();
		System.out.println("Pareten kolorea: " + this.paretenKolore);
		System.out.println("Alokairu prezioa: " + this.alokairuPrezioa());
	}
}