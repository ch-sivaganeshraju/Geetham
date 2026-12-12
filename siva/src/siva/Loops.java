package siva;

import java.util.Scanner;

public class Loops {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Loops loops = new Loops();
		System.out.println("Enter the work you want to do!");
		String work = scanner.nextLine();
		if (work.equals("table")) {

			loops.table(scanner);
		}
		if (work.equals("even")) {
			loops.even();
		}
		if (work.equals("odd")) {
			loops.odd();
		}
		if (work.equals("picture")||work.equals("pic")) {
			loops.picture(scanner);
		}
		if (work.equals("hello")||work.equals("h")) {
			loops.hello(scanner);
		}
		if (work.equals("dia")) {
			loops.dia();
		}
	}

	public void table(Scanner scanner) {
		System.out.println("Enter the table no :");
		int num = scanner.nextInt();
		for (int i = 1; i <= 10; i++) {
			System.out.println(num + "x" + i + "=" + num * i);
		}

	}

	public void even() {
		System.out.println("even numbers upto 100!");
		for (int j = 0; j <= 100; j++) {
			if (j % 2 == 0) {
				System.out.println(j);
			}
		}
	}

	public void odd() {
		System.out.println("Odd numbers upto 100!");
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 1) {
				System.out.println(i);
			}
		}
	}

	public void picture(Scanner scanner) {
		System.out.println("Enter any int value to print the table!");
		int num1 = scanner.nextInt();
		for (int i = 0; i < num1; i++) {
			for (int j = 0; j < num1; j++) {

				if (i == 0 || j == 0 || i == num1 - 1 || j == num1 - 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}

			}
			System.out.println();
		}

	}

	public void hello(Scanner scanner) {
		System.out.println("Enter a int value !");
	   int num =scanner.nextInt();
	    int i =0;
	   while(i<num) {
		   System.out.print("_");
		   i++;
	   }
	   
	}

	public void dia() {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {

				if (i == 0 || j == 0 || i == 4 || j == 4) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}

			}
			System.out.println();
		}
	}

}
