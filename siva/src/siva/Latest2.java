package siva;

public class Latest2 {

	public static void main(String[] args) {
		Latest2 latest2 = new Latest2 ();
		boolean finalval =latest2.complete();
		System.out.println(finalval);
		
		char finalname = latest2.complete1();
		System.out.println(finalname);
		

	}
	public boolean complete() {
		boolean val=true;
		return val;
	}
	public char complete1() {
		char name = 's';
		return name;
	}

}
