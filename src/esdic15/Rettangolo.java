package esdic15;


public class Rettangolo {
	// dichiarazioni variabili
	private int base, altezza;
	int area;

	// costruttore personalizzato
	public Rettangolo(int base, int altezza) {
		setBase(base);
		setAltezza(altezza);
	}
	
	// costruttore predefinito
	public Rettangolo() {}
	
	// metodo setter della base per escludere numeri <= 0
	public void setBase(int base) {
		// il valore della base non può essere <= 0
			if (base > 0 && base != getAltezza()) {
				this.base = base;
			} else {
				System.out.println("La base di un rettangolo deve sempre essere maggiore di 0.");
			}
	}
	
	public int getBase() {
		return base;
	}
	
	// metodo setter dell'altezza per escludere numeri <= 0
	public void setAltezza(int altezza) {
		// anche il valore dell'altezza non può essere <= 0
			if (altezza > 0 && altezza != getBase()) {
				this.altezza = altezza;
			} else {
				System.out.println("L'altezza di un rettangolo deve sempre essere maggiore di 0.");
			}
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
