package siva;
import java.util.Scanner;
public class Args {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a double value ::");
		double salary1 = salary(scanner.nextDouble());
		System.out.println(salary1);
		
		
		scanner.close();
		

	}
	public static double salary(double salary) {
		double preincriment = 1234.0;
		double finalsal = preincriment+salary;
		return finalsal;
	}
}
