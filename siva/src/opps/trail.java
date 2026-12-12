package opps;

import java.util.Scanner;

public class trail  {
	
	private String name;
	private String email;
	
	public trail(String name , String email) {
		
		this.name = name;
		this.email =email;
		
		
		
	}
	

	public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     
     System.out.println("Enter Your Name :");
     String name = scanner.nextLine();
     System.out.println("Enter Your Email ID");
     String email = scanner.nextLine();
     
     trail t = new trail(name,email);
    
     
     

	}
	
	public void login(Scanner scanner) {
		
		
	}

}
