package scanner;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int x;
		x = sc.nextInt();
		//A VARIAVEL sc.next FAZ COM QUEM ALGO QUE EU DIGITE SEJA ARMAZENADO
		//COLOCAR int ou double QUANDO FOR ALGUM NUMERO 
		//sc,next
		//sc.nextInt
		//sc.nextDouble
		// O ".charAt(0), IDENTIFICA APENAS A PRIMEIRA LETRA 
		//EXEMPLO::::: x = sc.next().charAt(0);
		System.out.println("Voce digitou:" + x);
		
		sc.close();
	}

}
