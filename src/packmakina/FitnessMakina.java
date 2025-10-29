package packmakina;


import packinfo.ErreserbaException;
/**
 * FitnessMakina klaseak entrenamendu makinak errepresentatzen ditu.
 * @author Iker Perez Anza
 * @version v1
 */
public class FitnessMakina implements Comparable<FitnessMakina>{

	private String izena;
	private String mota;
	private int urte;
	private ErreserbaTaula noizLibre;
	
	public FitnessMakina(String izena) {
		this(izena, 0);
	}
	
	public FitnessMakina(String izena, int urte) {
		this.izena = izena;
		
		try {
			this.setUrtea(urte);
		} catch (IllegalArgumentException e) {
			System.out.print(e.getMessage());
		}
		
		this.noizLibre = new ErreserbaTaula();
	}
	
	public boolean libreDago(int ord) {
		return this.noizLibre.libreDago(ord);
	}
	
	public boolean erreserbatu(int ord) throws ErreserbaException {
		
		if (this.noizLibre.libreDago(ord) == false) {
			throw new ErreserbaException("Jada erreserbatuta dago.");
		}
		return this.noizLibre.erreserbatu(ord);
	}
	
	public void setUrtea(int urtea) throws IllegalArgumentException {
		if (urtea >= 0 && urtea <= 20) {
			this.urte = urtea;
		} else {
			throw new IllegalArgumentException("Balio ez egokia.");
		}
	}
	
	public boolean equals(Object o) {
		boolean devol = false;
		if (this == o) {
			devol = true;
		} else {
			if (getClass() !=  o.getClass()) {
				devol = false;
			} else {
				FitnessMakina ftM = (FitnessMakina) o;
				devol = (this.izena.equals(ftM.izena));
			}
		}
		return devol;
	}
	
	public String toString() {
		return (this.izena + "#" + this.mota + "#" + this.urte);
	}
	
	public ErreserbaTaula getErreserbaTaula() {
		return this.noizLibre;
	}
	
	public String erreserbaTaulaString() {
	    return this.noizLibre.toString();
	}
	
	public String getMota() {
		return this.mota;
	}
	
	public void setMota(String mota){
        this.mota = mota;
	}
	
	public String getIzena() {
		return this.izena;
	}
	
	public int getUrtea() {
		return this.urte;
	}
	
	/**
	 * Makinak erakusten ditu pantailan
	 * 20 karaktere edo gehiago duten izenak eta motak bakarrik 19 karaktere inprimatuko ditu bestela kiroldegi menua apurtu egiten da.
	 */
	public void erakutsiMakina() {
		if (this.izena.length() >= 20) {
		    System.out.printf("%-20s", this.izena.substring(0, 19));
		} else {
		    System.out.printf("%-20s", this.izena);
		}
		
		if (this.mota.length() >= 20) {
		    System.out.printf("%-20s", this.mota.substring(0, 19));
		} else {
		    System.out.printf("%-20s", this.mota);
		}
		
	    System.out.printf("%-10s", this.urte);
	    this.getErreserbaTaula().aldatuEgoera();
	    System.out.println("");
	}

	public int compareTo(FitnessMakina o) {
		return (this.izena.compareTo(o.izena));
	}
}