package siva;

import java.util.Scanner;

public class Loops1 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Loops1 loops = new Loops1();

		loops.symbolt(scanner);
		loops.symbolc(scanner);
		loops.slantline(scanner);

	}

	public void symbolt(Scanner scanner) {
		System.out.print("Enter any int value to print T : ");
		int n = scanner.nextInt();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i == 0 || j == n / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		int i = 0;
		while (i < n) {
			int j = 0;
			while (j < n) {
				if (i == 0 || j == n / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
				j++;
			}
			System.out.println();
			i++;

		}
		int k = 0;
		do {
			int j = 0;
			do {
				if (k == 0 || j == n / 2) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
				j++;
			} while (j < n);
			System.out.println();
			k++;
		} while (k < n);

	}

	public void symbolc(Scanner scanner) {
		System.out.print("Enter any int value to print C : ");
		int n= scanner.nextInt();
		for (int i =0;i<n;i++) {
			for (int j=0;j<n;j++) {
				if (i==0||j==0||i==n-1) {
					System.out.print("* ");
						
					}else {
						System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		System.out.println();
		System.out.println();
		int k=0;
		while(k<n) {
			int l=0;
			while(l<n) {
				if (k==0||l==0||k==n-1) {
					System.out.print("* ");
						
					}else {
						System.out.print("  ");
                    }
				l++;
			}
			System.out.println();
			k++;
			
		}
	}
	public void slantline(Scanner scanner) {
		System.out.print("Enter any int value to print a slant line  : ");
		int n = scanner.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==j) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println();
		System.out.println();
		
		
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==j||i+j==n-1||i-j==(n-1)/2||i+j==(n-1)/2||j-i==n+(n-1)/2||j+i==n+(n-1)/2||i==0) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

}
