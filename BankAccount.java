package pw3_solution;

 class BankAccount {
	 private String ownerName;
	    private double balance;

	  BankAccount(String ownerName, double balance) {
	        this.ownerName = ownerName;
	        this.balance = balance;
	    }

 void deposit(double amount) {
	        this.balance += amount;
	    }

 void withdraw(double amount) {
	 if (amount <= balance) {
	            this.balance -= amount;
	        }
	    }

 double getBalance() {
	        return balance;
 }
 
 public String getOwnerName() {
	        return ownerName;
	    }

 void setOwnerName(String name) {
	        this.ownerName = name;
	    }
 void setBalance(double balance) {
	        this.balance = balance;
	    }

 public String toString() {
	        return "Owner: " + ownerName + ", Balance: " + balance;
	    }
	}
	class TestBankAccount {
		
 public static void main(String[] args) {
	        BankAccount acc = new BankAccount("Ahmed", 1000.0);
	        acc.deposit(500.0);
	        acc.withdraw(200.0);
	        acc.setOwnerName("khouloud");
	        acc.setBalance(2000.0);
	        System.out.println(acc.toString());
	    }
	}

