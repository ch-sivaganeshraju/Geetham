package siva;

import java.util.Scanner;

public class second {

	public static void main(String[] arg) {

		Scanner scanner = new Scanner(System.in);

		second second = new second();
		int i=0;
        while(i>0) {
		System.out.println("Enter 'cal' to do calculations::");
		System.out.println("Enter 'pass' to enetr password:");

		String work = scanner.nextLine();

		if (work.equals("cal")) {
			System.out.println("Enter the symbol such as +,-,x,/,%");

			char sysmbol = scanner.next().charAt(0);

			if (sysmbol == '+') {
				int add = second.addition(scanner);
				System.out.println(add);
			}

			if (sysmbol == '-') {
				int sub = second.subtract(scanner);
				System.out.println(sub);
			}

			if (sysmbol == 'x') {
				int mult = second.multiplication(scanner);
				System.out.println(mult);
			}

			if (sysmbol == '/') {
				double div = second.division(scanner);
				System.out.println(div);
			}

			if (sysmbol == '%') {
				double per = second.percent(scanner);
				System.out.println(per);
			}
		}
        
		    if(work.equals("pass")) {
			second.password(scanner);} 
			

	}
	}

	public int addition(Scanner scanner) {
		System.out.println("Enter any int value to add");

		int number1 = scanner.nextInt();
		int number2 = scanner.nextInt();

		int number = number1 + number2;
		System.out.print("The result is ::");

		return number;

	}

	public int subtract(Scanner scanner) {
		System.out.println("Enter any two int values to subtract");

		int number3 = scanner.nextInt();
		int number4 = scanner.nextInt();

		int sub = number3 - number4;
		System.out.print("The result is ::");

		return sub;

	}

	public int multiplication(Scanner scanner) {
		System.out.println("Enter two int values to multiply ::");

		int number1 = scanner.nextInt();
		int number2 = scanner.nextInt();
		int number = number1 * number2;
		System.out.print("The result is ::");

		return number;

	}

	public double division(Scanner scanner) {
		System.out.println("Enter two int values to divide ::");

		double number1 = scanner.nextInt();
		double number2 = scanner.nextInt();
		double number = number1 / number2;
		System.out.print("The result is ::");

		return number;
	}

	public double percent(Scanner scanner) {

		System.out.println("Enter your product original price::");
		double number1 = scanner.nextDouble();
		System.out.println("Enter Discount percentage  ::");
		double number2 = scanner.nextDouble();

		double percentage = number2 * number1 / 100;
		double price = number1 - percentage;
		System.out.println("Price after discount:" + price);
		System.out.print("The discount is ::");

		return percentage;
	}

	public  void password(Scanner scanner) {

		System.out.println("Enter your password ::");
		long pass = scanner.nextLong();
		
		System.out.println("Enter your name ;");
		
		String name = scanner.nextLine();
		
		if ((pass == 3524)&&(name.equals("siva"))) {
			
			System.out.println("Your password is correct");
			
			
			System.out.println("welcome"+name);
			
			
			
			
			
		} else {
			System.out.println("Your password is incorrect");
		}
         
	}
	

	
}
