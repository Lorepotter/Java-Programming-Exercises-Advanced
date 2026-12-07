package it.unibs.ps.BankAccountEreditary;

public class BankAccount {
    private double balance;
    
    public BankAccount() {
        balance = 0;
    }
    
    public BankAccount(double initialBalance)    {   
        deposit(initialBalance);
    }

    public double getBalance()    {   
        return balance;
    }
    
    public void deposit(double amount)  {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }
        balance = balance + amount;
    }

    public void withdraw(double amount)  {
        if (amount > balance || amount <= 0) {
            throw new IllegalArgumentException();
        }
        balance = balance - amount;
    }

    public void transfer(double amount, BankAccount other) { 
        withdraw(amount);
        other.deposit(amount);
    }
    
    public String toString() {
        return getClass().getName()+": "+"balance: "+this.getBalance()+"€.";
	}
    
    public boolean equals(Object other) {
    	if(other instanceof BankAccount) {
    		BankAccount acc = (BankAccount) other;
    		if(this.getBalance() == acc.getBalance()) {
    			return true;
    		} else {
    			return false;
    		}
    	}
    	return false;
    }

}