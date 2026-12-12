package siva;

 import java.util.Scanner;

public class Combine {

	public static void main(String[] args) {
		
		  Scanner scanner = new Scanner(System.in);
		  
		  System.out.println("Enter two int values");
		  int num1 = scanner.nextInt();
		  int num2 = scanner.nextInt();
		  System.out.println(num1+num2);
		  System.out.println(num1-num2);
		  System.out.println(num1%num2);
		  System.out.println(num1*num2);
		  System.out.println(num1/num2);
		  System.out.println("-----------------------------------------------------");
		  
		  System.out.println(num1);
		  num1+= 3;
		  System.out.println(num1);
		  num1-=3;
		  System.out.println(num1);
		  num1/=4;
		  System.out.println(num1);
		  num1%=2;
	      System.out.println(num1);
		  System.out.println("-----------------------------------------------------");
		  int a =10;
		  System.out.println(a++);
		  System.out.println(a);
		  System.out.println(++a);
		  System.out.println(a);
		  System.out.println(a--);
		  System.out.println(a);
		  System.out.println(--a);
		  System.out.println(a);

	}

}
