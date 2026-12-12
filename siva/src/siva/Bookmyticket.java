package siva;

import java.util.Scanner;

public class Bookmyticket {
	static long mobilenumber = 9392862876l;
	static int otp = 3524;
	static String status;
	static int bookingcount;
	static int i = 0;
	static int totalrevenue;
	static int dummytotalrevenue;
	static int dummyprice;
	static int ticketPrice;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Bookmyticket book = new Bookmyticket();
		login(scanner, book);

	}

	public static void login(Scanner scanner, Bookmyticket book) {

		System.out.println("Hello user Welcome book my ticket!");
		int attempts = 3;
		boolean status = true;
		while (attempts > 0) {
			System.out.println("Enter your mobile number:");
			long mobile = scanner.nextLong();
			if (mobile == mobilenumber) {
				System.out.println("Enter 4 digit OTP:");
				int userotp = scanner.nextInt();
				scanner.nextLine();

				if (userotp == otp) {
					System.out.println("Enter your name :");
					String username = scanner.nextLine();
					System.out.println("Welcome  " + username);
					for (int i = 0; i < 45; i++) {
						System.out.print("_");
					}
					System.out.println();

					book.mainmenu(scanner);
					status = false;
					break;

				} else {
					System.out.println("Incorrect OTP !!");
					attempts--;

				}
			} else {
				System.out.println("Invalid mobile number !!");
				attempts--;

			}
			if (attempts == 0) {
				System.out.println("Your Account has been Blocked!");
			}
		}
	}

	public void mainmenu(Scanner scanner) {
		System.out.println("Select any one from the below options.");
		System.out.println("1.Book Train (or) Bus Tickets.");
		System.out.println("2.View Booking status.");
		System.out.println("3.Booking History.");
		System.out.println("4.Exit");
		System.out.println("Enter your Choice");
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();
		int n = scanner.nextInt();

		switch (n) {
		case 1:
			location(scanner);
			break;
		case 2:
			status(scanner, status, bookingcount);
			break;
		case 3:
			bookingnum(scanner, status, bookingcount);
			break;
		case 4:
			System.out.println("Thanks for using BookMyTicket!");
			break;
		}

	}

	public void location(Scanner scanner) {
		System.out.println("please select the initaial station");
		System.out.println("1.Macherla      2.Piduguralla  ");
		System.out.println("3.Sattenapalli  4.Gurajala     ");
		scanner.nextLine();
		String start = scanner.nextLine();
		System.out.println("Your Boarding point is " + start);
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();

		System.out.println("Enter your Destination point :");
		System.out.println("1.Guntur     2.Vijayawada ");
		System.out.println("3.Hyderabad  4.Vizag     ");
		String end = scanner.nextLine();

		System.out.println("Your Drop point is " + end);
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();

		fair(scanner, start, end);

	}

	// cases of start and end point are present in the fair method.
	// 1.Macherla
	// 2.piduguralla
	// 3.sattenappli
	// 4.gurajala

	public void fair(Scanner scanner, String start, String end) {
		if ((start.equals("Macherla") || start.equals("mcl") || start.equals("1"))
				&& (end.equals("Guntur") || end.equals("gnt") || start.equals("1"))) {
			System.out.println(" The Distance between Mcherla to Guntur is 131km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();

			int ds = 131;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Piduguralla") || start.equals("pdrl") || start.equals("2"))
				&& (end.equals("Guntur") || end.equals("gnt") || start.equals("1"))) {

			System.out.println(" The Distance between Piduguralla to Guntur is 79km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 79;
			mode(mode, ds, scanner, start, end);
		}
		if ((start.equals("Sattenapalli") || start.equals("sat") || start.equals("3"))
				&& (end.equals("Guntur") || end.equals("gnt") || start.equals("1"))) {

			System.out.println(" The Distance between Satenappalii to Guntur is 60km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 60;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Gurajala") || start.equals("grl") || start.equals("4"))
				&& (end.equals("Guntur") || end.equals("gnt") || start.equals("1"))) {

			System.out.println(" The Distance between Gurajala to Guntur is 100km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 100;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Macherla") || start.equals("mcl") || start.equals("1"))
				&& (end.equals("Vijayawada") || end.equals("vjw") || start.equals("2"))) {

			System.out.println(" The Distance between Macherla to Vijayawada is 170km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 170;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Piduguralla") || start.equals("pdrl") || start.equals("2"))
				&& (end.equals("Vijayawada") || end.equals("vjw") || start.equals("2"))) {

			System.out.println(" The Distance between piduguralla to Vijayawada is 100km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 100;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Sattenapalli") || start.equals("sat") || start.equals("3"))
				&& (end.equals("Vijayawada") || end.equals("vjw") || start.equals("2"))) {

			System.out.println(" The Distance between Sattenapalli to Vijayawada is 70km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 70;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Gurajala") || start.equals("grl") || start.equals("4"))
				&& (end.equals("Vijayawada") || end.equals("vjw") || start.equals("2"))) {

			System.out.println(" The Distance between Gurajala to Vijayawada is 130km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 130;
			mode(mode, ds, scanner, start, end);

		}

		if ((start.equals("Macherla") || start.equals("mcl") || start.equals("1"))
				&& (end.equals("Hyderabad") || end.equals("hyd") || start.equals("3"))) {
			System.out.println(" The Distance between Mcherla to Hyderabad is 170km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();

			int ds = 170;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Piduguralla") || start.equals("pdrl") || start.equals("2"))
				&& (end.equals("Hyderabad") || end.equals("hyd") || start.equals("3"))) {

			System.out.println(" The Distance between Piduguralla to Hyderabad is 250km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 250;
			mode(mode, ds, scanner, start, end);
		}
		if ((start.equals("Sattenapalli") || start.equals("sat") || start.equals("3"))
				&& (end.equals("Hyderabad") || end.equals("hyd") || start.equals("3"))) {

			System.out.println(" The Distance between Satenappalii to Hyderabad is 280km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 280;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Gurajala") || start.equals("grl") || start.equals("4"))
				&& (end.equals("Hyderabad") || end.equals("hyd") || start.equals("3"))) {

			System.out.println(" The Distance between Gurajala to Hyderabad is 190km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 190;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Macherla") || start.equals("mcl") || start.equals("1"))
				&& (end.equals("Vizag") || end.equals("vzg") || start.equals("4"))) {
			System.out.println(" The Distance between Mcherla to Vizag is 500km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();

			int ds = 500;
			mode(mode, ds, scanner, start, end);

		}
		if ((start.equals("Piduguralla") || start.equals("pdrl") || start.equals("2"))
				&& (end.equals("Vizag") || end.equals("vzg") || start.equals("4"))) {

			System.out.println(" The Distance between Piduguralla to Vizag is 430km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 430;
			mode(mode, ds, scanner, start, end);
		}
		if ((start.equals("Sattenapalli") || start.equals("sat") || start.equals("3"))
				&& (end.equals("Vizag") || end.equals("vzg") || start.equals("4"))) {

			System.out.println(" The Distance between Satenappalii to Vizag is 400km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 400;
			mode(mode, ds, scanner, start, end);
		}
		if ((start.equals("Gurajala") || start.equals("grl") || start.equals("4"))
				&& (end.equals("Vizag") || end.equals("vzg") || start.equals("4"))) {

			System.out.println(" The Distance between Gurajala to Vizag is 470km");
			System.out.println("Please select the mode of transport:");
			System.out.println(" 1.Bus   2.Train");
			String mode = scanner.next();
			int ds = 470;
			mode(mode, ds, scanner, start, end);

		}
	}

	// Fare of tickets are mentioned in the mode method.

	public void mode(String mode, int ds, Scanner scanner, String start, String end) {

		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 131)) {
			System.out.println("Bus fair is 180 ruppes.");
			seat(scanner, 180, start, end);
		}
		if (mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 131)) {
			System.out.println("Train fair is 30 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 30);
			mainmenu(scanner);
		}

		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 79)) {
			System.out.println("Bus fair is 100 ruppes.");
			seat(scanner, 100, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 79))) {
			System.out.println("Train fair is 20 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 20);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 60)) {
			System.out.println("Bus fair is 80 ruppes.");
			seat(scanner, 80, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 60))) {
			System.out.println("Train fair is 20 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 20);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 100)) {
			System.out.println("Bus fair is 130 ruppes.");
			seat(scanner, 130, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 100))) {
			System.out.println("Train fair is 30 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 30);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 170)) {
			System.out.println("Bus fair is 200 ruppes.");
			seat(scanner, 200, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 170))) {
			System.out.println("Train fair is 30 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 30);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 70)) {
			System.out.println("Bus fair is 100 ruppes.");
			seat(scanner, 100, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 70))) {
			System.out.println("Train fair is 20 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 20);
			;
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 130)) {
			System.out.println("Bus fair is 180 ruppes.");
			seat(scanner, 180, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 130))) {
			System.out.println("Train fair is 30 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 30);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 250)) {
			System.out.println("Bus fair is 350 ruppes.");
			seat(scanner, 350, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 250))) {
			System.out.println("Train fair is 170 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 170);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 280)) {
			System.out.println("Bus fair is 380 ruppes.");
			seat(scanner, 380, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 280))) {
			System.out.println("Train fair is 200 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 200);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 190)) {
			System.out.println("Bus fair is 300 ruppes.");
			seat(scanner, 300, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 190))) {
			System.out.println("Train fair is 90 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 90);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 500)) {
			System.out.println("Bus fair is 780 ruppes.");
			seat(scanner, 780, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 500))) {
			System.out.println("Train fair is 500 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 500);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 430)) {
			System.out.println("Bus fair is 450 ruppes.");
			seat(scanner, 450, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 430))) {
			System.out.println("Train fair is 300 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 300);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 400)) {
			System.out.println("Bus fair is 400 ruppes.");
			seat(scanner, 400, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 400))) {
			System.out.println("Train fair is 250 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 250);
			mainmenu(scanner);
		}
		if (mode.equals("Bus") || (mode.equals("bus") || mode.equals("1")) && (ds == 470)) {
			System.out.println("Bus fair is 470 ruppes.");
			seat(scanner, 470, start, end);

		}
		if ((mode.equals("Train") || mode.equals("train") || mode.equals("2") && (ds == 470))) {
			System.out.println("Train fair is 400 ruppes.");
			bookingcount = ++i;
			status = "Booking completed ....";
			tickettrain(scanner, start, end, 400);
			mainmenu(scanner);
		}

	}

	protected void seat(Scanner scanner, int price, String start, String end) {
		for (int i = 0; i < 30; i++) {
			System.out.print("_");
		}
		System.out.println("                             ");
		System.out.println("                           💿");
		System.out.println(" 01.💺 02.💺       24.💺 25.💺");
		System.out.println(" 03.💺 04.💺       26.💺 27.💺");
		System.out.println(" 05.💺 06.💺       28.💺 29.💺");
		System.out.println(" 07.💺 08.💺       30.💺 31.💺");
		System.out.println(" 09.💺 10.💺       32.💺 33.💺");
		System.out.println(" 11.💺 12.💺       34.💺 35.💺");
		System.out.println(" 13.💺 14.💺       36.💺 37.💺");
		System.out.println(" 15.💺 16.💺       38.💺 39.💺");
		System.out.println(" 17.💺 18.💺       40.💺 41.💺");
		System.out.println(" 19.💺 20.💺 21.💺 22.💺 23.💺");
		for (int j = 0; j < 30; j++) {
			System.out.print("_");
		}
		System.out.println("                         ");

		ticketPrice = numofseats(scanner, price);
		totalrevenue += ticketPrice;

		
		System.out.println("Do You Want to Book Return Ticket ?");
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}

		System.out.println();
		scanner.nextLine();
		String again = scanner.nextLine();
		if (again.equals("Yes") || again.equals("yes")) {
			again(start, end, price, scanner);

		} else {
			for (int i = 0; i < 45; i++) {
				System.out.print("_");
			}
			System.out.println();
			System.out.println("Please pay the ticket fare !");
			System.out.println("To Mobile Number'9392862876'.");
			System.out.println("Thanks for using Bookymyticket!");
			for (int i = 0; i < 45; i++) {
				System.out.print("_");
			}

			status = "Booking completed ....";
			bookingcount++;
            totalrevenue = totalrevenue+ticketPrice;
			
			mainmenu(scanner);
		}
	}

	public void tickettrain(Scanner scanner, String start, String end, int price) {
		System.out.println("your ticket price is " + price + " Rupees only");
		int ticketPrice = numofseats(scanner, price);
		totalrevenue += ticketPrice;

		System.out.println("Do You Want to Book Return Ticket ?");
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}

		System.out.println();
		scanner.nextLine();
		String again = scanner.nextLine();
		if (again.equals("Yes") || again.equals("yes")) {
			againtrain(scanner, start, end, price);

		} else {
			for (int i = 0; i < 45; i++) {
				System.out.print("_");
			}
		}
	}

	public void again(String start, String end, int price, Scanner scanner) {

		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();
		System.out.println("Your Return Ticket Details!");
		System.out.println("From " + end + " To " + start);
		numofseats(scanner, price);

		System.out.println("Please  pay the ticket fare !");
		System.out.println("To Mobile Number'9392862876'.");
		System.out.println("Your Ticket Details will Be in Whatsapp.");
		System.out.println("Thanks For Using BookMyTicket!");
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();
		bookingcount++;
		status = "Booking completed";
		

		mainmenu(scanner);

	}

	public int numofseats(Scanner scanner, int price) {

	    System.out.print("Enter number of seats: ");
	    int numberOfSeats = scanner.nextInt();

	    if (numberOfSeats <= 0) {
	        System.out.println("Invalid number of seats!");
	        return 0;
	    }
              int[]a = new int[numberOfSeats];
               for (int i = 0; i < numberOfSeats; i++) {
	        System.out.print("Select seat number "+ i+":");
	        a[i] = scanner.nextInt();
	        
	    }
               for(int j=0;j<numberOfSeats;j++) {
            	   System.out.println("Selected Seat no : "+a[j]);
            	   
               }

	    int totalPrice = numberOfSeats * price;

	    System.out.println("Your Total Bill is: " + totalPrice);

	    return totalPrice;
	}

	public void againtrain(Scanner scanner, String start, String end, int price) {
		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();
		System.out.println();
		System.out.println("Your Return Ticket Details!");
		System.out.println("From " + end + " To " + start);
		int price1 = price * 2;

		System.out.println("Total Price for Round Trip :" + price1);
		System.out.println("Please  pay the ticket fare !");
		System.out.println("To Mobile Number'9392862876'.");
		System.out.println("Your Ticket Details will Be in Whatsapp.");
		System.out.println("Thanks For Using BookMyTicket!");
		// totalrevenue = price1
		// dummytotalrevenue
		// dummyprice = dummyprice+

		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();

		status = "Booking completed";

		System.out.println();
		System.out.println();
		mainmenu(scanner);

	}

	public void bookingnum(Scanner scanner, String status, int bookingcount) {

	    System.out.println("Your Booking count is: " + bookingcount);
	    System.out.println("Total Revenue is: " + totalrevenue);

	    for (int i = 0; i < 45; i++) {
	        System.out.print("_");
	    }

	    System.out.println();

	    mainmenu(scanner);
	}


	public void status(Scanner scanner, String status, int bookingcount) {
		System.out.println("Your Booking Status is: " + status);

		for (int i = 0; i < 45; i++) {
			System.out.print("_");
		}
		System.out.println();
		mainmenu(scanner);

	}

}
