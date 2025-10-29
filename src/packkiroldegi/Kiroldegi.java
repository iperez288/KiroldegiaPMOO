package packkiroldegi;
/**
 * Kiroldegi klaseak kiroldegi bat errepresentatzen du, bertan instalazioak eta fitness makinak aurkitzen dira.
 * @author Iker Perez Anza
 * @version v1
 */
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

import javax.swing.JOptionPane;

import packinfo.ErreserbaException;
import packinstalazio.Frontoia;
import packinstalazio.Instalazio;
import packinstalazio.PadelPista;
import packmakina.FitnessMakina;

public class Kiroldegi {

	private static Kiroldegi instance;
	private ArrayList<Instalazio> arrayInstalazio;
	private ArrayList<FitnessMakina> arrayFitnessMakina;
	
	private Kiroldegi() {
		arrayInstalazio = new ArrayList<Instalazio>();
		arrayFitnessMakina = new ArrayList<FitnessMakina>();
	}
	
	public static Kiroldegi getInstance() {
		if (instance == null) {
			instance = new Kiroldegi();
		}
		return instance;
	}
	
	public void erregistratatuInstalazio(Instalazio instalazio) {
		this.arrayInstalazio.add(instalazio);
	}
	
	private boolean dago(FitnessMakina fitnessMakina) {
		int i = 0;
		boolean dago = false;
		while (i < arrayFitnessMakina.size() && !dago) {
			if (this.arrayFitnessMakina.get(i).equals(fitnessMakina)) {
				dago = true;
			}
			i++;
		}
		return dago;
	}
	
	public void erregistratuMakina(FitnessMakina fitnessMakina) throws IllegalArgumentException{
		if (!dago(fitnessMakina)) {
			this.arrayFitnessMakina.add(fitnessMakina);
		} else {
			throw new IllegalArgumentException(" Sartu duzun makina, jada erregistratuta dago kiroldegian.");
		}
	}
	
	public ArrayList<FitnessMakina> erreserbaGehiago(int ordu){
		ArrayList<FitnessMakina> newArray = new ArrayList<FitnessMakina>();
		int i = 0;
		while (i < this.arrayFitnessMakina.size()) {
			if (this.arrayFitnessMakina.get(i).getErreserbaTaula().zenbatOrdu() >= ordu) {
				newArray.add(this.arrayFitnessMakina.get(i));
			}
			i++;
		}
		
		return newArray;
	}
	
	public FitnessMakina makinaLibre(String mota, int ordu) throws ErreserbaException {
        FitnessMakina makina = null;
        int i = 0;
        boolean irten = false;

        while (i < this.arrayFitnessMakina.size()) {
            if (this.arrayFitnessMakina.get(i).getMota().equals(mota) && this.arrayFitnessMakina.get(i).libreDago(ordu) && !irten) {
            	makina = this.arrayFitnessMakina.get(i);
                irten = true;
            }
            i++;
        }
        
        if (makina == null) {
        	throw new ErreserbaException("\n " + mota + " makina ez dago libre " + ordu + "h tan \n");
        }
        
        return makina;
    }
	
	public String erreserbatuMakina (String mota, int ordu) {
		FitnessMakina makina = null;
		
		try {
			makina = this.makinaLibre(mota, ordu);
		} catch (ErreserbaException e) {
			System.out.print(e.getMessage());
		}
		
		String izena = null;
		
		if (makina != null) {
			izena = makina.getIzena();
			try {
				makina.erreserbatu(ordu);
			} catch (ErreserbaException e) {
				System.out.print(e.getMessage());
			}
		}
		return izena;
	}
	
	public void printIzenaIrekiOrdua() {
		int i = 0;
		while (i < this.arrayInstalazio.size()) {
			System.out.println("Izena: " + this.arrayInstalazio.get(i).getIzena() + "  Irekiera ordua: " + this.arrayInstalazio.get(i).getIrekieraOrdua());
			
			i++;
		}
	}
	
	public void ordenatuMakinak() {
		Collections.sort(this.arrayFitnessMakina);
	}
	
	public void erakutsiFrontoiak() {
		int i = 0;
		int kont = 0;
		
		while (i < this.arrayInstalazio.size() && kont <= 3) {
			if (this.arrayInstalazio.get(i) instanceof Frontoia) {
				Frontoia frontoia = (Frontoia) this.arrayInstalazio.get(i);
				System.out.println("Izena: " + frontoia.getIzena() + "  Estaldura: " + frontoia.getEstaldura());
				kont++;
			}
			i++;
		}
	}
	
	public int zenbatAtondu() {
		int i = 0;
		int kont = 0;
		
		while (i < this.arrayInstalazio.size()){
			if (this.arrayInstalazio.get(i) instanceof Frontoia || this.arrayInstalazio.get(i) instanceof PadelPista) {
				kont++;
			}
			i++;
		}
		return kont;
	}
	
	public void erakutsiMakinak() {
		for (int i = 0; i < this.arrayFitnessMakina.size(); i++) {
			this.arrayFitnessMakina.get(i).erakutsiMakina();
		}
	}
	
	public void erakutsiInstalazioak() {
		for (int i = 0; i < this.arrayInstalazio.size(); i++) {
			this.arrayInstalazio.get(i).erakutsiInstalazioak();
			System.out.print("\n");
		}
	}
	
	public int ezabatuMakinak(int urte) {
		Iterator<FitnessMakina> here = this.arrayFitnessMakina.iterator();
		int kop = 0;
		while (here.hasNext()) {
			FitnessMakina next = here.next();
			if (next.getUrtea() == urte) {
				here.remove();
				kop++;
			}
		}
		return kop;
	}
	
	public void irakurriMakinakFitxategitik() {
		
		Scanner es;
		
		String fitxategiIzena = JOptionPane.showInputDialog("Sartu fitxategiaren izena: ");
		JOptionPane.showMessageDialog(null, "Fitxategiaren izena: " + fitxategiIzena + ".txt");
		
		try {
			es = new Scanner(new FileReader("./data/" + fitxategiIzena + ".txt"));
			while (es.hasNext()) {
				String line = es.nextLine();
				String parts[] = line.split("#");
				if (parts.length == 3) {
					try {
						String izena = parts[0];
						String mota = parts[1];
						int urteKop = Integer.parseInt(parts[2]);
						
						FitnessMakina fm = new FitnessMakina(izena, urteKop);
						fm.setMota(mota);
						
						try {
							this.erregistratuMakina(fm);
							System.out.println(" " + parts[0] + " kiroldegian erregistratuta");
						} catch (IllegalArgumentException e) {
							System.out.println(" " + parts[0] + " jada badago kiroldegian.");
						}
						
					} catch (NumberFormatException e) {
    					System.out.println(" Balio okerra fitxategian: " + parts[0] + " makinak saltatu du errorea --> " + parts[2] + " balioa esleitzen saiatu da.");
    				} catch (ArrayIndexOutOfBoundsException e) {
    					System.out.println(" Balio okerra fitxategian: " + parts[0]);
    				}
				}
			}
			es.close();
		} catch (FileNotFoundException e) {
			System.out.println(" Fitxategia ez da aurkitu.");
		}
	}
	
	public void fitxategianGorde() {
		
		String fitxategiIzena = JOptionPane.showInputDialog("Sartu fitxategiaren izena: ");
		JOptionPane.showMessageDialog(null, "Fitxategiaren izena: " + fitxategiIzena + ".txt");
		
		try {
			FileWriter fw = new FileWriter("./data/" + fitxategiIzena + ".txt");
			int i = 0;
			while (i < this.arrayFitnessMakina.size()) {
				fw.write(this.arrayFitnessMakina.get(i).toString() + "\n");
				i++;
			}
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public boolean motaHorretakoMakinaDago (String mota){
		boolean dago = false;
		int i = 0;
		
		while (i < this.arrayFitnessMakina.size() && !dago) {
			if (this.arrayFitnessMakina.get(i).getMota().equals(mota)) {
				dago = true;
			}
			i++;
		}
		return dago;
	}
	
	public boolean listaHutsa () {
		boolean hutsa = false;
		if (this.arrayFitnessMakina.isEmpty()) {
			System.out.println(" Ez dago makinarik kiroldegian");
			hutsa = true;
		}
		return hutsa;
	}
	
	public void ezabatuKiroldegitikMakinaIzenarenArabera (String makinaIzena) {
		Iterator<FitnessMakina> here = this.arrayFitnessMakina.iterator();
		while (here.hasNext()) {
			FitnessMakina next = here.next();
			if (next.getIzena().equals(makinaIzena)) {
				here.remove();
			}
		}
	}
}