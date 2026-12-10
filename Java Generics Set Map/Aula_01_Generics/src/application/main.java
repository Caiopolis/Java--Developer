package application;

import java.util.Scanner;

import services.PrintService;

public class main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		PrintService<Integer> ps = new PrintService<>(); //Nessa aula vimos o Generics que servem para criar estruturas e métodos reutilizáveis que funcionam com diferentes tipos sem perder segurança de tipo
		
		System.out.print("Qauntos valores ?");
		int n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			Integer value = sc.nextInt();
			ps.addValue(value);
		}

		ps.print();
		Integer x = ps.first();
		System.out.println("First: " + x);
		
		sc.close();
	}

}

