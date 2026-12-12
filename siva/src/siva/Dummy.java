package siva;

import java.util.Scanner;

public class Dummy {
	static String name1 = "1";

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		rough(sc);
		
		
		
		
		sc.close();
	}
	
	public static void rough(Scanner sc) {
		System.out.println("Enter your name");
		String name =sc.nextLine();
		if(name.equals(name1)) {
			System.out.println("hi");
		}
		
	}
}
