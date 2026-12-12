package siva;

import java.util.Scanner;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;

public class admin {
	private String username;
	private String password;
	
    public admin(String username, String password) {
    	this.username = username;
    	this.password = password;
    	
    	
    }
	public admin() {
		// TODO Auto-generated constructor stub
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		admin am = new admin();
		LocalDate today = LocalDate.now();
		LocalTime time = LocalTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-mm-yyyy");
		String formatteddate = today.format(formatter);
		
		
		System.out.println("Main Menu ");
		System.out.println("1.Login");
		System.out.println("2.Register User");
	    System.out.println("3.View Security Logs");
		System.out.println("4.System Information");
		System.out.println("5.Exit");
		int choice = scanner.nextInt();
		
		switch(choice) {
		case 1:
		am.login(scanner,formatteddate,today,time);	
		break;
		case 2:
		break;
		case 3:
		break;
		case 4:
		break;
		case 5:
			break;
		
		}
		
        
       
	}
	public void login(Scanner scanner,String formatteddate,LocalDate today,LocalTime time) {
		
		System.out.println("Enter Username :");
		String useranme = scanner.nextLine();
		System.out.println("Enter Password");
		String password = scanner.nextLine();
		admin ad = new admin(username,password);
		
		
		try {
			BufferedReader reader = new BufferedReader(new FileReader("users.txt"));
			String line;
			boolean loginSuccessful = false;
			while ((line = reader.readLine()) != null) {
				String[] userData = line.split(",");
				String savedUsername = userData[0];
				String savedPassword = userData[1];

				if (username.equals(savedUsername) && password.equals(savedPassword)) {

					loginSuccessful = true;
					break;
				}
			
		}catch(IOException e) {
			
		}
		
		
	
		
		
		
		
	}

}
