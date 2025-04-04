package Package;

public class Demo24Main {

	public static void main(String[] args) {
		Demo24Bank b = new Demo24Bank();
		b.setAcc_no(123);
		b.setName("Sukuna Duraisamy");
		b.setBalance(5000);
		System.out.println("Account number: "+b.getAcc_no()+", "+"Account holder: "+b.getName()+", "+"Balance: "+b.getBalance());
		System.out.println();
		
		/*Demo24Bank b1 = new Demo24Bank();
		b1.setAcc_no(456);
		b1.setName("Duraisamy");
		b1.setBalance(500000);
		System.out.println("Account number: "+b1.getAcc_no()+", "+"Account holder: "+b1.getName()+", "+"Balance: "+b1.getBalance());
		System.out.println();*/
		
		Demo24Bank b2 = new Demo24Bank();
		b2.setAcc_no(789);
		b2.setName("Nandhithasri");
		b2.setBalance(50000);
		System.out.println("Account number: "+b2.getAcc_no()+"\nAccount holder: "+b2.getName()+"\nBalance: "+b2.getBalance());
	}
}