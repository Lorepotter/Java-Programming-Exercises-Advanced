package it.unibs.ps.BankAccountClassic;

public class BankAccount {
	private static final int minValAmount = 0;
	private static final String msgBankAccount = "il conto con numero: %d, ha un saldo pari a: %.2f€.";
	private double balance;
	private int accountNumber;
	private static int lastAssignedNumberr = 100;
	
	public BankAccount() {
		lastAssignedNumberr++;
		this.accountNumber = lastAssignedNumberr;
		this.balance = 0.00;
	}
	
	public String toString() {
		return String.format(msgBankAccount, this.getAccountNumber(), this.getBalance());
	}
	
	public double getBalance() {
		return this.balance;
	}
	
	public int getAccountNumber() {
		return this.accountNumber;
	}
	
	public boolean deposit(double x) {
		if(x > minValAmount) {
			this.balance = this.balance + x;
			return true;
		}
		return false;
	}
	
	public boolean withdraw(double x) {
		if(x > minValAmount && x <= this.balance) {
			this.balance = this.balance - x;
			return true;
		}
		return false;
	}
}
