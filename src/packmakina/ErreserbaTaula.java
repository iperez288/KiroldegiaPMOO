package packmakina;
import java.util.Arrays;
/**
 * ErreserbaTaula klaseak 24 ordutako erreserba egoera adierazten du.
 * @author Iker Perez Anza
 * @version v1
 */
public class ErreserbaTaula {
	
	private boolean[] erreserbaTaula;
	private final int MAX_ORD = 24;
	
	public ErreserbaTaula() {
		erreserbaTaula = new boolean[MAX_ORD];
		for (int i = 0; i < MAX_ORD; i++) {
			this.erreserbaTaula[i] = true;
		}
	}
	
	public boolean erreserbatu(int ord) {
		boolean erreserbatu = false;
		if (this.erreserbaTaula[ord] == true) {
			this.erreserbaTaula[ord] = false;
			erreserbatu = true;
		}
		return erreserbatu;
	}
	
	public int zenbatOrdu() {
		int i = 0;
		int kont = 0;
		while (i < MAX_ORD) {
			if (this.erreserbaTaula[i] == false) {
				kont++;
			}
			i++;
		}
		return kont;
	}
	
	public int lehenengoaLibre() {
		int i = 0;
		boolean irten = false;
		int lehenOrdua = -1;
		
		while (i < this.MAX_ORD && !irten) {
			if (libreDago(i)) {
				irten = true;
				lehenOrdua = i;
			}
			i++;
		}
		return lehenOrdua;
	}
	
	public boolean libreDago(int ord) {
		if (this.erreserbaTaula[ord] == true) {
			return true;
		} else {
			return false;
		}
	}
	
	public String toString() {
	    return Arrays.toString(erreserbaTaula);
	}

	public void hustu() {
		for (int i = 0; i < MAX_ORD; i++) {
			this.erreserbaTaula[i] = true;
		}
	}
	/**
	 * Metodo hau KiroldegiMenua klasean erabiltzen den erreserba taula erakusteko. Makina libre dago "L" jartzen duenean, bestela "X".
	 */
	public void aldatuEgoera() {
		for (int i = 0; i < this.MAX_ORD; i++) {
			if (this.erreserbaTaula[i] == true) {
				System.out.print(" L  ");
			} else {
				System.out.print(" X  ");
			}
		}
	}
}