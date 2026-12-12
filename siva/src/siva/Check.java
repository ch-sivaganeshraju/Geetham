package siva;

public class Check {

	public static void main(String[] args) {
	
     one();
	}	
	protected static void one() {
		System.out.println("hello");
		
	}public void login(Scanner scanner) throws FileNotFoundException {
		int attempts = 3;
		while (attempts > 0) {
			System.out.println("Enter Your User Name : ");
			String username = scanner.nextLine();
			System.out.println("Enter your Password : ");
			String password = scanner.nextLine();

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
				}

				

				if (loginSuccessful) {
					System.out.println("Login successful!");
					menu(scanner, username, password);
					break;
					} else if (!username.equals(savedUsername) ) {
	                       System.out.println("Invalid Username !");
	                       attempts--;
	                       System.out.println("Remaining attempts "+ attempts);
					}else if(!password.equals(savedPassword)) {
							System.out.println("Incorrect password !");
							attempts--;
							System.out.println("Remaining attempts "+ attempts);
						}
					
//				} else {
//				}
//				System.out.println("Invalid username or password.");
//				attempts--;
//				System.out.println("Remaining Attempts :" + attempts);
			}

			catch (IOException e) {
				System.out.println("No users found. Please signup first.");
				signup(scanner);
			}
		}
	}

	public void signup(Scanner scanner) {
		while(true) {
		System.out.println("Enter a new User Name: ");
		String username = scanner.nextLine();

		System.out.println("Enter a new password:");
		String password = scanner.nextLine();
		
		
		

		try {
			BufferedReader reader = new BufferedReader(new FileReader("users.txt"));
			String line;
			boolean loginSuccessful = false;
			while ((line = reader.readLine()) != null) {
				String[] userData1 = line.split(",");
				String savedUsername1 = userData1[0];
				String savedPassword1 = userData1[1];
				
				if(savedUsername1.equals(username)) {
					System.out.println("Username is already taken please try another username !");
					
				}else if(!savedUsername1.equals(username)) {
				
				

			FileWriter writer = new FileWriter("users.txt", true);

			writer.write(username + "," + password + "\n");

			writer.close();

			System.out.println("Signup successful!");
			
			
			System.out.println();
			System.out.println();
			System.out.println();
			System.out.println("Welcome "+username);
			menu(scanner,username,password);
			break;}
				

		} }catch (IOException e) {
			System.out.println("Error saving user.");
		}}

	}


}
