package siva;

import java.util.Scanner;

public class Loops2 {

	public static void main(String[] args) {
		Loops2 loops = new Loops2();
		Scanner scanner = new Scanner(System.in);
		loops.alphabet(scanner);

	}
	public void alphabet(Scanner scanner) {
		System.out.println("Enter any int");
		int n = scanner.nextInt();
		for (int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==0||i==2||i==1&&j==0||i==3&&j==n-1||i==n-1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print(" ");
		
			
				for(int N=0;N<n;N++) {
					if(i==0||N==2||i==n-1) {
						System.out.print("* ");
					}else {
						System.out.print("  ");
					}
				}
				System.out.print(" ");
				
				for(int m=0;m<n;m++) {
					if(m==0&&i==0||m==0&&i==1||m==0&&i==2||m==1&&i==3||i==n-1&&m==2||i==3&&m==3||m==4&&(i==0||i==1||i==2)) {
						System.out.print("* ");
					}else {
						System.out.print("  ");
					}
				}
				System.out.println( );
			}
		}
		
	}


