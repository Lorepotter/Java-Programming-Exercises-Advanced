package it.unibs.ps.BankAccountEreditary;

public class SavingsAccount extends BankAccount {  
    private double interestRate;
    
    public SavingsAccount(double rate) {
        super();               
        interestRate = rate;
    }

    public SavingsAccount(double initialBalance, double rate)  {
        super(initialBalance); 
        interestRate = rate;
    }

    public double getInterestRate()     {   
        return interestRate;
    }

    public void addInterest()      {
        super.deposit(getBalance() * interestRate / 100);
    }
    
    public String toString() {
    	return super.toString()+" Interest rate: "+this.getInterestRate()+"%.";
    }
    
    public boolean equals(Object other) {
	    	if(other instanceof SavingsAccount) {
	    	SavingsAccount acc = (SavingsAccount) other;
	    	if(super.equals(other) && this.interestRate == acc.getInterestRate()) {
	    		return true;
	    	}
	    	return false;
    	}
    	return false;
    }
}
