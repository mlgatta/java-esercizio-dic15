package esdic15;

import java.util.Scanner;

public class RettangoloScannerTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		// 1° rettangolo
		
		// prima istanza di un oggetto di tipo rettangolo = rettangolo1
		RettangoloScanner rettangolo1 = new RettangoloScanner();
		
		// acquisizione dei valori di base e altezza
		System.out.println("Inserisci la base del primo rettangolo: ");
		int base1 = input.nextInt();
		
		System.out.println("Inserisci l'altezza del primo rettangolo: ");
		int altezza1 = input.nextInt();
		
		// dimensioni passate tramite gli argomenti di un metodo
		rettangolo1.impostaDimensioni(base1, altezza1);
		
		// calcolo dell'area 
		System.out.println("Area del primo rettangolo: " + rettangolo1.calcolaArea() + "m²");
		
		// disegno la forma del rettangolo con un simbolo a piacere, rispettando le proporzioni
		rettangolo1.disegnaForma('@');
		
		// ----------------------------------------------------------------------------------
		
		
		// 2° rettangolo
		
		// col costruttore personalizzato, prima di instanziare devo avere gli argomenti da passargli
		System.out.println("\nInserisci la base del secondo rettangolo: ");
		int base2 = input.nextInt();
		System.out.println("Inserisci l'altezza del secondo rettangolo: ");
		int altezza2 = input.nextInt();
		
		// seconda istanza di un oggetto di tipo rettangolo = rettangolo2, dimensioni passate tranite costruttore personalizzato
		RettangoloScanner rettangolo2 = new RettangoloScanner(base2, altezza2);
		
		// calcolo dell'area 
		System.out.println("Area del secondo rettangolo: " + rettangolo2.calcolaArea() + "m²");
				
		// disegno la forma del rettangolo con un simbolo a piacere, rispettando le proporzioni
		rettangolo2.disegnaForma('€');
		
		
		input.close();
		System.exit(0);
	}

}
