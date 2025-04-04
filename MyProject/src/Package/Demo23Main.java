package Package;

public class Demo23Main {

	public static void main(String[] args) {
		Demo23Bank b;
		
		b = new Demo23Canara();
		System.out.println("Interest is: "+b.getRateOfInterest());

		b = new Demo23Bank();
		System.out.println("Interest is: "+b.getRateOfInterest());
		
		b = new Demo23Bob();
		System.out.println("Interest is: "+b.getRateOfInterest());
	}

}
