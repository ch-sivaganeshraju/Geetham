package siva;

import java.util.Scanner;

public class Logistics {

	public static void main(String[] args) {
		Scanner scanner =new Scanner(System.in);
		
		Logistics logistics = new Logistics();
		logistics.picture(scanner);
		
		
	}
		public void picture(Scanner scanner) {
			
			for (int i = 0; i < 4; i++) {
				for (int j = 0; j < 4; j++) {

					if (i == 0 || j == 0 || i == 3 || j == 3) {
						System.out.print("* ");
					} else {
						System.out.print(" ");
					}
					System.out.println();
				}
			}

	

}
}