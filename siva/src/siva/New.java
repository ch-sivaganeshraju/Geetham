package siva;

public class New {

	public static void main(String[] args) {
		
		
        
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {

				if (i == 0 || j == 0 || i == 4 || j == 4) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
				System.out.println( );} 
			}
			

	}

	public int integer() {
		int number1 = 16;
		int number2 = 13;
		int number = number1 + number2;
		return number;

	}

	public long ln() {
		long num3 = 8977l;
		long num4 = 89992l;
		long num = num3 + num4;
		return num;
	}

	public double decimal() {
		double number3 = 2.5;
		double number4 = 4.8;
		double dec = number3 + number4;
		return dec;

	}

	public char car() {
		char name1 = 's';
		return name1;

	}

	public boolean bo() {
		boolean b = true;
		return b;
	}

	public String st() {
		String name = "siva";
		return name;

	}

	public float fl() {
		float num1 = 2.99870f;
		float num2 = 4.35735937f;
		float num = num1 + num2;
		return num;

	}

	public static void all() {

		New n = new New();

		System.out.println();
		System.out.println(n.ln());
		System.out.println(n.decimal());
		System.out.println(n.car());
		System.out.println(n.bo());
		System.out.println(n.st());
		System.out.println(n.fl());
	}
}
