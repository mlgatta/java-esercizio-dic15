package esdic15;

public class RettangoloTest {

	public static void main(String[] args) {

		// 1° rettangolo
		
		// prima istanza di un oggetto di tipo rettangolo = rettangolo1
		Rettangolo rettangolo1 = new Rettangolo();
		
		//  dichiarazione dei valori di base e altezza
		int base1 = 5;
		
		int altezza1 = 3;
		
		// dimensioni passate tramite gli argomenti di un metodo
		rettangolo1.impostaDimensioni(base1, altezza1);
		
		// calcolo dell'area 
		System.out.println("Area del primo rettangolo: " + rettangolo1.calcolaArea() + "m²");
		
		// disegno la forma del rettangolo con un simbolo a piacere, rispettando le proporzioni
		rettangolo1.disegnaForma('@');
		
		// ----------------------------------------------------------------------------------
		System.out.println();
		
		// 2° rettangolo
		
		// seconda istanza di un oggetto di tipo rettangolo = rettangolo2, dimensioni passate tramite costruttore personalizzato
		Rettangolo rettangolo2 = new Rettangolo(6, 3);
		
		// calcolo dell'area 
		System.out.println("Area del secondo rettangolo: " + rettangolo2.calcolaArea() + "m²");
				
		// disegno la forma del rettangolo con un simbolo a piacere, rispettando le proporzioni
		rettangolo2.disegnaForma('€');

	}

}
