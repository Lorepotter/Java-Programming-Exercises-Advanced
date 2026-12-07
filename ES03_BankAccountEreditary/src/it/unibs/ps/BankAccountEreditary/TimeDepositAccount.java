package it.unibs.ps.BankAccountEreditary;

public class TimeDepositAccount extends SavingsAccount {
	private static double EARLY_WITHDRAWAL_PENALTY = 20.0;
	private int monthsLeft;
	
	public TimeDepositAccount(int months, double rate) {
		super(rate);
		this.monthsLeft = months;
	}
	
	public TimeDepositAccount(double initialBalance, double rate, int months) {
		super(initialBalance, rate);
		this.monthsLeft = months;
		 
	}
	
	public int getMonthsLeft() {
		return this.monthsLeft;
	}
	
	public void withdraw(double amount) {
		if(this.monthsLeft > 0) {
			super.withdraw(EARLY_WITHDRAWAL_PENALTY);;
		}
		super.withdraw(amount);
	}
	
	public void addInterest() {
		super.addInterest();
		this.monthsLeft--;
	}
	
	public String toString() {
		return super.toString()+" months left: "+this.getMonthsLeft()+" months.";
	}

	public boolean equals(Object other) {
		if(other instanceof TimeDepositAccount) {
			TimeDepositAccount acc = (TimeDepositAccount) other;
			if(super.equals(other) && this.monthsLeft == acc.getMonthsLeft()) {
				return true;
			}
			return false;
		}
		return false;
	}
}
