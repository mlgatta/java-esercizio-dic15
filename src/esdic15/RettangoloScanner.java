package esdic15;

import java.util.Scanner;

public class RettangoloScanner {
	// dichiarazioni variabili
	private int base, altezza;
	int area;
	
	Scanner input = new Scanner(System.in);

	// costruttore personalizzato
	public RettangoloScanner(int base, int altezza) {
		setBase(base);
		setAltezza(altezza);
	}
	
	// costruttore predefinito
	public RettangoloScanner() {}
	
	public void setBase(int base) {
		// il valore della base non può essere <= 0
		boolean ancora = true;
		
		do {
			if (base > 0) {
				this.base = base;
				ancora = false;
			} else {
				System.out.println("La base di un rettangolo deve sempre essere maggiore di 0.");
				System.out.print("Inserisci la base del rettangolo: ");
				base = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getBase() {
		return base;
	}
	
	public void setAltezza(int altezza) {
		// anche il valore dell'altezza non può essere <= 0
		boolean ancora = true;
		
		do {
			if (altezza > 0) {
				this.altezza = altezza;
				ancora = false;
			} else {
				System.out.println("L'altezza di un rettangolo deve sempre essere maggiore di 0.");
				System.out.print("Inserisci l'altezza del rettangolo: ");
				altezza = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getAltezza() {
		return altezza;
	}
	
	// metodo con formula per calcolare e ottenere l'area di un rettangolo
	public int calcolaArea() {
		area = base * altezza; 
		return area;
	}
	
	// metodo per impostare le dimensioni del rettangolo
	public void impostaDimensioni(int base, int altezza) {
		setBase(base);
		setAltezza(altezza);
	}
	
	// metodo per disegnare il rettangolo rispettando le proporzioni
	public void disegnaForma(char carattere) {
		for (int i = 0; i < getAltezza(); i ++) {
			for (int j = 0; j < getBase(); j ++) {
				System.out.print(carattere);
			}
			System.out.println();
		}
	}
	
	
}
