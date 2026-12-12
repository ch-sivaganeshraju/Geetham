package siva;

public class Latest1 {

	public static void main(String[] args) {
		Latest1 latest1=new Latest1();
		latest1.salary();
		
		Latest2 latest2 = new Latest2 ();
		boolean finalval =latest2.complete();
		System.out.println(finalval);
		
		char finalname = latest2.complete1();
		System.out.println(finalname);

	}
	public double salary() {
		int preincriminentsalary =20000; 
		double postincriminentsalary =2.5;
		double salary =preincriminentsalary+postincriminentsalary;
		return salary;
	}

}
