package Package;

public class BankAccMain {

	public static void main(String[] args) {
		BankAcc Person1 = new BankAcc(123,"Dhivya",5000);
		//Person1.showDetails();
		Person1.deposit(500);
		//Person1.showDetails();
		Person1.withdraw(2000);
		Person1.showDetails();
		
		
		BankAcc Person2 = new BankAcc();
		Person2.acc_number = 456;
		Person2.acc_name = "Sowmiya";
		Person2.acc_balance = 100;
	//	Person2.showDetails();
		Person2.withdraw(200);
		//Person2.showDetails();
		
		
		BankAcc[] Persons = new BankAcc[3];
		
		Persons[0] = new BankAcc(789,"Sukuna",400);
		Persons[1] = new BankAcc(123,"Nandhitha",500);
		Persons[2] = new BankAcc(456,"Srinivas",5000);
		
		Persons[0].showDetails();
		Persons[1].showDetails();
		Persons[2].showDetails();
		
		Persons[1].withdraw(2000);
		
		System.out.println();
		//Persons[1].showDetails();
		
		Persons[2].deposit(2000);
		Persons[2].showDetails();
	}

}
