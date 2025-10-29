package packinstalazio;
import java.util.Arrays;

/**
 * Instalazio klaseak kiroldegiaren instalazioak adierazten du.
 * @author Iker Perez Anza
 * @version v1
 */

public class Instalazio implements Comparable<Instalazio>{

	private String izena;
    private static int KODE_KONTATZAILE = 0;
    private int KODE;
	private int irekiera;
	private int itxiera;
	private String[] kirolLista;
	private final int MAX_KIROL = 8;
	private String unekoKirol;
	
	public Instalazio(String izena) {
		this.izena = izena;
		this.KODE = ++ KODE_KONTATZAILE;
		this.setIrekiera(7);
		this.setItxiera(22);
		this.kirolLista = new String[MAX_KIROL];
	}
	
	public boolean equals(Object o) {
		boolean devol = false;
		if (this == o) {
			devol = true;
		} else {
			if (o == null) {
				devol = false;
			} else {
				if (getClass() != o.getClass()) {
					devol = false;
				} else {
					Instalazio instalazio = (Instalazio) o;
					devol = this.izena.equals(instalazio.izena);
				}
			}
		}
		return devol;
	}
	
	public boolean onartzenDu(String kirol) {
		int i = 0;
		boolean onartu = false;
		while (i < this.MAX_KIROL && !onartu) {
			if (this.kirolLista[i] == kirol) {
				onartu = true;
			}
			i++;
		}
		return onartu;
	}
	
	public void gehituKirola(String kirol) {
		int i = 0;
		boolean irten = false;
		
		while (i < this.MAX_KIROL && !irten &&!onartzenDu(kirol)) {
			if (this.kirolLista[i] == null) {
				this.kirolLista[i] = kirol;
				irten = true;
			}
			i++;
		}
	}
	
	public void erakutsiInstalazioak() {
		System.out.println("Izena: " + getIzena());
		System.out.println("Kodea: " + getKodea());
		System.out.println("Irekiera ordua: " + getIrekieraOrdua());
		System.out.println("Itxiera ordua: " + getItxieraOrdua());
		System.out.println("Kirol lista: " + toString());
		System.out.println("Uneko kirola: " + getUnekoKirola());
	}
	
	public String eguneratuUnekoKirola(String kirol) {
		if (onartzenDu(kirol)) {
			this.unekoKirol = kirol;
		}
		return this.unekoKirol;
	}
	
	public String inheritancePath(){
		return ("Instalazio");
	}
	
	public void printInheritancePath() {
		System.out.print(inheritancePath());
	}

	public void setIrekiera(int irekiera) {
		this.irekiera = irekiera;
	}

	public void setItxiera(int itxiera) {
		this.itxiera = itxiera;
	}
	
	public String getIzena() {
		return this.izena;
	}
	
	public int getIrekieraOrdua() {
		return this.irekiera;
	}
	
	public int getItxieraOrdua() {
		return this.itxiera;
	}
	
	public int getKodea() {
		return this.KODE;
	}
	
	public String toString() {
	    return Arrays.toString(this.kirolLista);
	}
	
	public String getUnekoKirola() {
		return this.unekoKirol;
	}

	public int compareTo(Instalazio o) {
		return (this.izena.compareTo(o.izena));
	}
}
