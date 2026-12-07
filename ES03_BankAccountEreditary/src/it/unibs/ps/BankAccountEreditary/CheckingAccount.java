package it.unibs.ps.BankAccountEreditary;

public class CheckingAccount extends BankAccount {
    public static final int FREE_TRANSACTIONS = 3;
    public static final double TRANSACTION_FEE = 2.0;
    private int transactionCount;
    
    public CheckingAccount() {
        super();               
        transactionCount = 0;  
    }

    public CheckingAccount(double initialBalance)  {
        super(initialBalance); 
        transactionCount = 0;  
    }

    public CheckingAccount(double initialBalance, int initialTransCount)  {
        super(initialBalance); 
        transactionCount = initialTransCount; 
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public void deposit(double amount) {  
        super.deposit(amount); 
        transactionCount++;        
    }

    public void withdraw(double amount)  {
        super.withdraw(amount); 
        transactionCount++;
    }
    
    public void deductFees()  {
        if (transactionCount > FREE_TRANSACTIONS)  {
            double fees = TRANSACTION_FEE *  (transactionCount - FREE_TRANSACTIONS);
            super.withdraw(fees);
        }
        transactionCount = 0;
    }
    
    public String toString() {
    	return super.toString()+" transactions count: "+this.getTransactionCount()+" transactions.";
    }
    
    public boolean equals(Object other) {
	    	if(other instanceof CheckingAccount) {
	    	CheckingAccount acc = (CheckingAccount) other;
	    	if(super.equals(other) && this.transactionCount == acc.getTransactionCount()) {
	    		return true;
	    	}
	    	return false;
    	}
    	return false;
    }
}
