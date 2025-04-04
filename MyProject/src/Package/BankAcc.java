package Package;

public class BankAcc {
		int acc_number;
		String acc_name;
		float acc_balance;
		
		public void deposit(int amount)
		{
			acc_balance = acc_balance+amount;
			System.out.println("Amount Deposited Successfully to your bank account");
		}
		
		public void withdraw(int amount)
		{
			if(acc_balance > amount)
			{
			acc_balance = acc_balance-amount;
			System.out.println("Amount Withdraw Successfully to your bank account");
			}
			else
			{
				System.out.println("Insufficient Amount");
			}
		}
		
		public BankAcc(int no, String name, float balance)
		{
			this.acc_number = no;
			this.acc_name = name;
			this.acc_balance = balance;
		}
		
		public BankAcc()
		{
			 
		}
		
		public void showDetails()
		{
			System.out.println("Account_Number: "+acc_number+" "+"Account_Name: "+acc_name+" "+"Account Balance: "+acc_balance);
			System.out.println();
			System.out.println("-------------------------------------------------------------------");
		}
	}