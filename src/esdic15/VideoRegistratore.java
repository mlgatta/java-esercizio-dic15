package esdic15;

import java.util.Scanner;

public class VideoRegistratore {
	
	// campi private perché incapsulati, cioè non accessibili direttamente dall'esterno della classe
	private int canale;
	private int anno, mese, giorno, ora, minuti;
	private int durata;
	
	Scanner input = new Scanner(System.in);
	
	// inizio incapsulamento
	
	public void setCanale(int canale) {
		// regola: i canali che si vedono a Valmadrera sono all'incirca tra i 180 e i 250, metto 250 come totale per comodità
		boolean ancora = true;
		
		do {
			if (canale > 0 && canale <= 250) {
				this.canale = canale;
				ancora = false;
			} else {
				System.out.println("Il range dei canali disponibili è tra 0 e 250."); // regola non rispettata, la ribadisco
				System.out.print("Inserisci il canale che vuoi registrare: ");
				canale = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getCanale() {
		return canale;
	}
	
	// ------------------------------------------------------------
	
	public void setAnno(int anno) {
		// regola: l'anno potrà essere da quello corrente perché non si può registrare un programma già trasmesso in passato, fino ad un massimo di 3 anni futuri, perché non si può prevedere di registrare così oltre in futuro, la tecnologia cambia
		boolean ancora = true;
		
		do {
			if (anno >= 2026 && anno <= 2029) {
				this.anno = anno;
				ancora = false;
			} else {
				System.out.println("Puoi registrare programmi solo dall'anno corrente e fino a 3 anni futuri. Si accettano solo anni dal 2026 al 2029."); // regola non rispettata, la ribadisco
				System.out.print("Inserisci l'anno in cui inizierà la registrazione: ");
				anno = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getAnno() {
		return anno;
	}
	
	// ------------------------------------------------------------
	
	public void setMese(int mese) {
		// regola: i mesi sono da 1 a 12
		boolean ancora = true;
		
		do {
			if (mese >= 1 && mese <= 12) {
				this.mese = mese;
				ancora = false;
			} else {
				System.out.println("Mese inserito inesistente. I mesi vanno da 1 a 12. Si prega di inserire un mese valido."); // regola non rispettata, la ribadisco
				System.out.print("Inserisci il mese in cui inizierà la registrazione: ");
				mese = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getMese() {
		return mese;
	}
	
	// ------------------------------------------------------------
	
	public void setGiorno(int giorno) {
		// regola: i giorni vanno in base al mese
		boolean ancora = true;
		
		do {
			switch (getMese()) {
				case 1, 3, 5, 7, 8, 10, 12:
					if (giorno >= 1 && giorno <= 31) {
						this.giorno = giorno;
						ancora = false;
					} else {
						System.out.println("Giorno del mese inserito inesistente. Si prega di inserire un giorno da 1 a 31 per il mese scelto."); // regola non rispettata, la ribadisco
						System.out.print("Inserisci il giorno in cui inizierà la registrazione: ");
						giorno = input.nextInt();
					}
					break;
				case 4, 6, 9, 11:
					if (giorno >= 1 && giorno <= 30) {
						this.giorno = giorno;
						ancora = false;
					} else {
						System.out.println("Giorno del mese inserito inesistente. Si prega di inserire un giorno da 1 a 30 per il mese scelto."); // regola non rispettata, la ribadisco
						System.out.print("Inserisci il giorno in cui inizierà la registrazione: ");
						giorno = input.nextInt();
					}
					break;
				case 2:
					if (giorno >= 1 && giorno <= 29) {
						this.giorno = giorno;
						ancora = false;
					} else {
						System.out.println("Giorno del mese inserito inesistente. Si prega di inserire un giorno da 1 a 29 per il mese scelto."); // regola non rispettata, la ribadisco
						System.out.print("Inserisci il giorno in cui inizierà la registrazione: ");
						giorno = input.nextInt();
					}
					// non mi serve inserire il default perché l'input del mese è già stato controllato nel setter setMese()
					/*break;
				default:
					System.out.println("Giorno inesistente");
					System.out.print("Inserisci il giorno in cui inizierà la registrazione: ");
					giorno = input.nextInt();*/
			}
		} while (ancora);
	}
	
	public int getGiorno() {
		return giorno;
	}
	
	// ------------------------------------------------------------
	
	public void setOra(int ora) {
		// regola: le ore vanno da 00 a 23
		boolean ancora = true;
		
		do {
			if (ora >= 00 && ora <= 23) {
				this.ora = ora;
				ancora = false;
			} else {
				System.out.println("Ora inserita non corretta. Le ore vanno da 00 a 23. Si prega di inserire un'ora valida."); // regola non rispettata, la ribadisco
				System.out.print("Inserisci l'ora in cui inizierà la registrazione: ");
				ora = input.nextInt();
				input.nextLine();
			}
		} while (ancora);
	}
	
	public int getOra() {
		return ora;
	}
	
	// ------------------------------------------------------------
	
	public void setMinuti(int minuti) {
		// regola: i minuti vanno da 1 a 59
		boolean ancora = true;
		
		do {
			if (minuti >= 0 && minuti <= 59) {
				this.minuti = minuti;
				ancora = false;
			} else {
				System.out.println("Minuti per l'ora inserita non corretti. I minuti vanno da 0 a 59. Si prega di inserire un numero per i minuti valido."); // regola non rispettata, la ribadisco
				System.out.print("Inserisci i minuti dell'ora in cui inizierà la registrazione: ");
				minuti = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getMinuti() {
		return minuti;
	}
	
	// ------------------------------------------------------------
	
	public void setDurata(int durata) {
		// regola: il videoregistratore riesce a registrare programmi fino ad un massimo di 5 ore (5 ore = 300 minuti -> la durata totale della registrazione è in minuti)
		boolean ancora = true;
		
		do {
			if (durata > 0 && durata <= 300) {
				this.durata = durata;
				ancora = false;
			} else {
				System.out.println("Le registrazioni devono essere di almeno 1 minuto, la durata massima consentita di è 300 minuti. Si prega di inserire un numero valido."); // regola non rispettata, la ribadisco
				System.out.print("Inserisci la durata della registrazione: ");
				durata = input.nextInt();
			}
		} while (ancora);
	}
	
	public int getDurata() {
		return durata;
	}
	
	// fine incapsulamento
	
	public void confermaRegistrazione() {
		System.out.println("La programmazione della registrazione è andata a buon fine.");
		System.out.println("La tua registrazione di " + getDurata() + " minuti, partirà il giorno " + getGiorno() + "-" + getMese() + "-" + getAnno() + " alle ore " + getOra() + " e " + getMinuti() + " minuti, sul canale " + getCanale() + " da te impostato.");
	}
}
