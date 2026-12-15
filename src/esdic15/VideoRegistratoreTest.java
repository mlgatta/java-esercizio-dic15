package esdic15;

import java.util.Scanner;

public class VideoRegistratoreTest {

	public static void main(String[] args) {
		VideoRegistratore mioVideoRegistratore = new VideoRegistratore();
		Scanner input = new Scanner(System.in);
		
		// inizializzazione dll'istanza miaSalaCinema
		System.out.print("Inserisci il canale che vuoi registrare (da 1 a 250): "); // le regole vanno presentate sempre prima dell'input
		mioVideoRegistratore.setCanale(input.nextInt()); // main invoca setCanale, che invoca nextInt()
		input.nextLine();
		
		System.out.print("Inserisci l'anno in cui vuoi che inizierà la registrazione (dall'anno corrente fino ad un max di 3 anni futuri): ");
		mioVideoRegistratore.setAnno(input.nextInt());
		input.nextLine();
		
		System.out.print("Inserisci il mese in cui vuoi che inizierà la registrazione (da 1 a 12): ");
		mioVideoRegistratore.setMese(input.nextInt());
		input.nextLine();
		
		System.out.print("Inserisci il giorno in cui vuoi che inizierà la registrazione (in base al mese da te scelto): ");
		mioVideoRegistratore.setGiorno(input.nextInt());
		input.nextLine();
		
		System.out.print("Inserisci l'ora in cui vuoi che inizierà la registrazione (da 00 a 23): ");
		mioVideoRegistratore.setOra(input.nextInt());
		input.nextLine();
		
		System.out.print("Inserisci i minuti dell'ora in cui vuoi che inizierà la registrazione (da 0 a 59): ");
		mioVideoRegistratore.setMinuti(input.nextInt());
		input.nextLine();
		
		System.out.print("Inserisci la durata della registrazione in minuti (almeno 1 minuto, max consentito 300): ");
		mioVideoRegistratore.setDurata(input.nextInt());
		input.nextLine();
		
		
		mioVideoRegistratore.confermaRegistrazione();
		
		input.close();
		System.exit(0);

	}

}