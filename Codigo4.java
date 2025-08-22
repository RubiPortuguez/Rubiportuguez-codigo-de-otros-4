package com.generation;
// Falta importación de Scanner
import java.util.Scanner;

public class Codigo4 {
//	Falta método main
	public static void main(String[] args) {

		Scanner s = new Scanner(System.in); // Faltaba System.in

		System.out.print("Turno del jugador 1 (introduzca piedra, papel o tijeras): ");
		String j1 = s.nextLine();

		System.out.print("Turno del jugador 2 (introduzca piedra, papel o tijeras): ");
	//  Scanner s2 = new Scanner(); No se necesita 
		String j2 = s.nextLine();
			

		if (j1.equals(j2)) {
			System.out.println("Empate");
		} else {
			int g = 2;
			switch(j1) {
			case "piedra":
				if (j2.equals("tijeras")) {
					g = 1;
				}
				break; // falta break

			case "papel":
				if (j2.equals("piedra")) {
					g = 1;
				} // falta }
				break; // falta break

			case "tijeras":
				if (j2.equals("papel")) {
					g = 1;
				}
				break; 

			default:
				break; // falta break
			}
			System.out.println("Gana el jugador " + g);  // se mete al else
		}

		
		s.close(); // se agrega .close 
	}
}


