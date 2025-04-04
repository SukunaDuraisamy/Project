package Package;

public class Demo25Main {

	public static void main(String[] args) {
		Demo25Bank b;
		b = new Demo25Icici();
		System.out.println("The rate of interest in ICICI is "+b.getRateOfInterest());

		b = new Demo25Sbi();
		System.out.println("The rate of interest in SBI is "+b.getRateOfInterest());
	}
}