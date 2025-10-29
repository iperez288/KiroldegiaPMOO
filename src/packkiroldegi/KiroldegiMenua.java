package packkiroldegi;
/**
 * KiroldegiMenua programa nagusiak kiroldegiaren kudeaketa egiten du.
 * @author Iker Perez Anza
 * @version v1
 */
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import packinstalazio.Frontoia;
import packinstalazio.FutbolZelaia;
import packinstalazio.Igerilekua;
import packinstalazio.PadelPista;
import packmakina.FitnessMakina;

public class KiroldegiMenua {
	
	private static Kiroldegi kiroldegi;
	private static Scanner scan;
	
	public static void main(String[] args) {
		
		kiroldegi = Kiroldegi.getInstance();
		scan = new Scanner (System.in);
		
		KiroldegiMenua.kargatuHasierakoMakinaInstalazioak();
		
		KiroldegiMenua.printMenuReadOption();
		
	}
	
	private static void kargatuHasierakoMakinaInstalazioak() {
		
		//FitnessMakinak
		FitnessMakina fm1 = new FitnessMakina("Zinta1");
		fm1.setMota("Zinta");
		FitnessMakina fm2 = new FitnessMakina("Zinta2");
		fm2.setMota("Zinta");
		FitnessMakina fm3 = new FitnessMakina("Zinta3");
		fm3.setMota("Zinta");
		FitnessMakina fm4 = new FitnessMakina("Bizikleta1");
		fm4.setMota("Bizikleta");
		FitnessMakina fm5 = new FitnessMakina("Bizikleta2");
		fm5.setMota("Bizikleta");
		FitnessMakina fm6 = new FitnessMakina("Bizikleta3");
		fm6.setMota("Bizikleta");
		FitnessMakina fm7 = new FitnessMakina("Bizikleta4");
		fm7.setMota("Bizikleta");
		FitnessMakina fm8 = new FitnessMakina("Arraun1");
		fm8.setMota("Arraun");
		
		//Instalazioak
		Frontoia instalazio1 = new Frontoia("frontoia1");
		Frontoia instalazio2 = new Frontoia("frontoia2", true);
		FutbolZelaia instalazio3 = new FutbolZelaia("futbolZelaia1");
		FutbolZelaia instalazio4 = new FutbolZelaia("futbolZelaia2");
		Igerilekua instalazio5 = new Igerilekua("igerilekua");
		PadelPista instalazio6 = new PadelPista("padelPista");
		
		//Kiroldegira gehitu
		kiroldegi.erregistratuMakina(fm1);
		kiroldegi.erregistratuMakina(fm2);
		kiroldegi.erregistratuMakina(fm3);
		kiroldegi.erregistratuMakina(fm4);
		kiroldegi.erregistratuMakina(fm5);
		kiroldegi.erregistratuMakina(fm6);
		kiroldegi.erregistratuMakina(fm7);
		kiroldegi.erregistratuMakina(fm8);
		
		kiroldegi.erregistratatuInstalazio(instalazio1);
		kiroldegi.erregistratatuInstalazio(instalazio2);
		kiroldegi.erregistratatuInstalazio(instalazio3);
		kiroldegi.erregistratatuInstalazio(instalazio4);
		kiroldegi.erregistratatuInstalazio(instalazio5);
		kiroldegi.erregistratatuInstalazio(instalazio6);
		
	}
	
	private static int irakurriTartekoZenbakia(int zenb1, int zenb2) {
		int emaitza = 0;
		boolean irten = false;
		while (!irten) {
			System.out.print("\n\n Sartu zure aukera: ");
			try {
				int zenbakia = scan.nextInt();
				System.out.print("\n");
				if (zenbakia >= zenb1 && zenbakia <= zenb2) { //zenb1 eta zenb2 tarte itxia
					emaitza = zenbakia;
					irten = true;
				} else {
					System.out.println(" Sartu [" + zenb1 + "-" + zenb2 + "] tarteko zenbaki bat.");
				}
			}catch (InputMismatchException e) {
				System.out.print(" Ez da zenbaki bat. Sartu [" + zenb1 + "-" + zenb2 + "] tarteko zenbaki bat.");
				scan.nextLine();
			}
		}
		return emaitza;
	}
	
	private static void printMenuReadOption() {
		
		boolean irten = false;
		while (!irten) {
		
		System.out.print("\n");
		System.out.println(" 0.-  Amaitu.");
		System.out.println(" 1.-  Makina erreserbatu: mota eta erreserba ordua irakurri eta erreserba egin.");
		System.out.println(" 2.-  Erreserba gehiago: zenbaki bat irakurri eta emandako kopurua baina erreserba gehiago dituzten makinak pantailatik erakutsiko ditu.");
		System.out.println(" 3.-  Kiroldegian fitxategiko makinak kargatu.");
		System.out.println(" 4.-  Kiroldegian dauden makina guztiak fitxategi batean gorde.");
		System.out.println(" 5.-  Makina guztiak ordenatu izenaren arabera eta pantailan erakutsi.");
		System.out.println(" 6.-  Kiroldegian dauden makina guztien informazioa erakutsi pantailan.");
		System.out.println(" 7.-  Zenbaki bat irakurri eta urte kopuru hori duten makinak ezabatu eta ezabatutako kopurua pantailan erakutsi.");
		System.out.println(" 8.-  Makina erreserbatu hainbat ordurako: hasierako eta amaierako orduak irakurrita tarteko orduak erreserbatu.");	
		System.out.println(" 9.-  Hondatutako makina: izena jaso eta kiroldegitik ezabatuko du.");
		
			
			int zenb = KiroldegiMenua.irakurriTartekoZenbakia(0, 9);
			
			switch(zenb) {
				case 0:
					
					irten = true;
					System.out.println("\n Irteten..");
					System.out.println(" ESKERRIKASKO!!");
					System.out.print(" IKER PEREZ ANZA");
					
					break;
				
				case 1:
					
					if (kiroldegi.listaHutsa()) {
						break;
					}
					
					System.out.println(" Makina erreserbatzen...");
					
					
					System.out.print(" Mota: ");
					boolean segi = true;
					String mota = scan.next();
					while (segi) {
						if (!kiroldegi.motaHorretakoMakinaDago(mota)) {
							System.out.print(" " + mota + " makina ez da existitzen kiroldegian. Saiatu berriz: ");
							mota = scan.next();
						} else {
							segi = false;
						}
					}
					
					System.out.print(" Erreserba ordua [0-23]: ");
					int erreserbaOrdua = KiroldegiMenua.readNum();
					boolean irten1 = false;
					while(!irten1) {
						if (erreserbaOrdua >= 0 && erreserbaOrdua <= 23) {
							irten1 = true;
						} else {
							System.out.print(" Saiatu berriz, tartetik kanpo [0-23]: ");
							erreserbaOrdua = KiroldegiMenua.readNum();
						}
					}
					
					kiroldegi.erreserbatuMakina(mota, erreserbaOrdua);
					
					break;
				
				case 2:
					
					if (kiroldegi.listaHutsa()) {
						break;
					}
					
					System.out.println(" Emandako kopurua baina erreserba gehiago dituzten makinak erakutsiko dira.");
					System.out.print(" Sartu erreserba kopurua: ");
					int erreserbaKopurua = KiroldegiMenua.readNum();
					
					System.out.print("\n\n");
					
					ArrayList<FitnessMakina> erreserbaGehiagoArray = new ArrayList<FitnessMakina>();
					
					erreserbaGehiagoArray = kiroldegi.erreserbaGehiago(erreserbaKopurua);
					
					KiroldegiMenua.printTable();
					
					for (int i = 0; i < erreserbaGehiagoArray.size(); i++) {
						erreserbaGehiagoArray.get(i).erakutsiMakina();
					}
					
					System.out.print("\n");
					System.out.printf("%100s", "(L-Libre X-Okupatua)");
					System.out.print("\n");
					
					break;
				
				case 3:
					
					System.out.println("");
					System.out.println(" Lehio berri bat ireki zaizu.");
					kiroldegi.irakurriMakinakFitxategitik();
					System.out.println("");
					
					break;
				
				case 4:
					
					System.out.println(" Lehio berri bat ireki zaizu.");
					kiroldegi.fitxategianGorde();
					
					
					break;
				
				case 5:
					
					kiroldegi.ordenatuMakinak();
					
					KiroldegiMenua.printTable();
					kiroldegi.erakutsiMakinak();
					
					System.out.print("\n");
					System.out.printf("%100s", "(L-Libre X-Okupatua)");
					System.out.print("\n");
					
					break;
				
				case 6:
					
					KiroldegiMenua.printTable();
					 
					kiroldegi.erakutsiMakinak();
					
					System.out.print("\n");
					System.out.printf("%100s", "(L-Libre X-Okupatua)");
					System.out.print("\n");
					
					break;
					
				case 7:
					
					System.out.print(" Sartu zenbakia bat, adin hori duten makinak ezabatzeko: ");
					int adin = KiroldegiMenua.readNum();
					int kop = kiroldegi.ezabatuMakinak(adin);
					System.out.print(" Ezabatutako makina kopurua = " + kop);
					System.out.print("\n");
					break;
				
				case 8:
					
					if (kiroldegi.listaHutsa()) {
						break;
					}
					
					System.out.println(" Makina erreserbatzen...");
					
					System.out.print(" Mota: ");
					String mota1 = scan.next();
					boolean segi1 = true;
					while (segi1) {
						if (!kiroldegi.motaHorretakoMakinaDago(mota1)) {
							System.out.print(" " + mota1 + " makina ez da existitzen kiroldegian. Saiatu berriz: ");
							mota1 = scan.next();
						} else {
							segi1 = false;
						}
					}
					
					KiroldegiMenua.erreserbatuTarteBatEmanda(mota1);
					
					
					break;
					
				case 9:
					
					if (kiroldegi.listaHutsa()) {
						break;
					}
					
					KiroldegiMenua.ezabaztuKiroldegitikHondatutakoMakina();
										
					break;
			}
		}
	}
	
	private static int readNum() {
		boolean irten = false;
		int zenb = -1;
			while (!irten) {
				try {
					zenb = scan.nextInt();
					irten = true;
				} catch (InputMismatchException e) {
					System.out.print(" Hori ez da zenbaki bat! Saiatu berriz: ");
					scan.nextLine();
				}
			}
			return zenb;
	}
	
	private static void printTable() {
		 System.out.printf("%-20s", "IZENA"); 
		 System.out.printf("%-20s", "MOTA"); 
		 System.out.printf("%-10s", "URTE");     
		 System.out.printf("%-98s", "00  01  02  03  04  05  06  07  08  09  10  11  12  13  14  15  16  17  18  19  20  21  22  23");                               
		 System.out.println("");
		
		 System.out.printf("%-20s", "-----"); 
		 System.out.printf("%-20s", "----"); 
		 System.out.printf("%-10s", "----");     
		 System.out.printf("%-98s", "----------------------------------------------------------------------------------------------");                               
		 System.out.println("");
	}
	
	private static void erreserbatuTarteBatEmanda(String mota) {
		
		System.out.print(" Hasierako erreserba ordua [0-23]: ");
		boolean irten2 = false;
		int erreserbaOrdua1 = KiroldegiMenua.readNum();
		while(!irten2) {
			if (erreserbaOrdua1 >= 0 && erreserbaOrdua1 <= 23) {
				irten2 = true;
			} else {
				System.out.print(" Saiatu berriz, tartetik kanpo [0-23]: ");
				erreserbaOrdua1 = KiroldegiMenua.readNum();
			}
		}
		
		System.out.print(" Amaierako erreserba ordua [0-23]: ");
		boolean irten3 = false;
		int erreserbaOrdua3 = KiroldegiMenua.readNum();
		while(!irten3) {
			boolean irten4 = false;
			while (!irten4) {
				if (erreserbaOrdua3 < erreserbaOrdua1) {
					System.out.print(" Amaierako ordua hasierako ordua baino handiagoa da, sartu berriz amaierako ordua: ");
					erreserbaOrdua3 = KiroldegiMenua.readNum();
				} else {
					irten4 = true;
				}
			}
			
			if (erreserbaOrdua3 >= 0 && erreserbaOrdua3 <= 23) {
				irten3 = true;
			} else {
				System.out.print(" Saiatu berriz, tartetik kanpo [0-23]: ");
				erreserbaOrdua3 = KiroldegiMenua.readNum();
			}
		}
		
		for (int i = erreserbaOrdua1; i <= erreserbaOrdua3; i++) {
			kiroldegi.erreserbatuMakina(mota, i);
		}
	}
	
	private static String ezabaztuKiroldegitikHondatutakoMakina() {
		
		System.out.print(" Sartu hondatutako makinaren izena: ");
		String makinaIzena = scan.next();
		
		kiroldegi.ezabatuKiroldegitikMakinaIzenarenArabera(makinaIzena);
		
		return makinaIzena;
	}
}