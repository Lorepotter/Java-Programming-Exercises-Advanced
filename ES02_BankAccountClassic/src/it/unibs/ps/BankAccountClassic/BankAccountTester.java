package it.unibs.ps.BankAccountClassic;
import java.util.Scanner;

public class BankAccountTester {

	private static final String msgRules = "Istruzioni per l'uso:\nper le opzioni indicate dalle lettere b e q digitare solo la lettera in maiuscolo o minuscolo\nMentre per le operazioni indicate dalle lettere d, w e a digitare la lettera in maiuscolo o minuscolo,\nseguita dopo uno spazio dal valore numerico che si vuole usare.";
	private static final String msgInsertOption = "Digitare la lettere dell'operazione che si vuole eseguire:  ";
	private static final String msgWelcome = "Benvenuto in BankAccount per gestire il proprio conto bancario.";
	private static final String msgInterestSuccesfully = "il tasso d'interesse pari al %.2f è stato applicato al conto con successo. Ora il saldo vale: %.2f.";
	private static final String msgInterestNotSuccesfully = "il tasso d'interesse pari al %.2f non è stato applicato al conto con successo. Riprovare inserendo un altro valore di tasso d'interesse da applicare.";
	private static final String msgWithdrawSuccesfully = "il prelievo di %.2f€ dal conto è avvenuto con successo. Ora il saldo vale: %.2f.";
	private static final String msgWithdrawNotSuccesfully = "il prelievo di %.2f€ dal conto non è avvenuto con successo. Riprovare inserendo un altro valore di denaro da prelevare.";
	private static final String msgDepositSuccesfully = "il deposito di %.2f€ sul conto è avvenuto con successo. Ora il saldo vale: %.2f.";
	private static final String msgDepositNotSuccesfully = "il deposito di %.2f€ dal conto non è avvenuto con successo. Riprovare inserendo un altro valore di denaro da depositare.";
	private static final String msgGoodBye = "Arrivederci";
	private static final String msgMenu = " --------------------------------\nInserisci il comando per scegliere l’operazione da effettuare sul proprio conto bancario:\n	D per depositare una determinata somma di denaro sul conto.\n	W per prelevare una determinata somma di denaro dal conto.\n	A  per aggiungere tassi d’interesse al proprio conto bancario.\n	B per mostrare a schermo il valore attuale del saldo del conto bancario.\n	Q per uscire dal menu e terminare le operazioni.\n--------------------------------";
	private static final String msgBalance = "Il saldo attuale del conto è pari a: %.2f€.";
	static BankAccount account = new BankAccount();
	public static void main(String[] args) {
		Scanner in  = new Scanner(System.in);
		String comeLine = "",cmd = "";
		Scanner toks = new Scanner(System.in);
		boolean done = false;
		System.out.println(msgWelcome);
		System.out.println(msgRules);
		while(done == false) {
			System.out.println(msgMenu);
			System.out.println(account.toString());
			System.out.println(msgInsertOption);
			comeLine = in.nextLine();
            toks = new Scanner(comeLine);  
            if (toks.hasNext()) {
                cmd = toks.next();
            }
            if(comeLine.equalsIgnoreCase("q")){
				done = true;
				System.out.println(msgGoodBye);
			} else if(comeLine.equalsIgnoreCase("b")) {
				System.out.println(String.format(msgBalance, account.getBalance()));
			} 
			if(cmd.equalsIgnoreCase("d") && toks.hasNext()) {
				deposit(toks);
			} else if(cmd.equalsIgnoreCase("w") && toks.hasNext()) {
				withdraw(toks);
			} else if(cmd.equalsIgnoreCase(msgRules) && toks.hasNext()) {
				addInterest(toks);
			}
		}
		in.close();
		toks.close();
	}
	private static void deposit(Scanner toks) {
		try {
			double amount = Double.parseDouble(toks.next());
			if(account.deposit(amount)) {
				System.out.println(String.format(msgDepositSuccesfully, amount, account.getBalance()));
			} else {
				System.out.println(String.format(msgDepositNotSuccesfully, amount));
			}
		} catch (NumberFormatException e) {
			System.out.println("Non e` un numero!");
		}
	}
	private static void withdraw(Scanner toks) {
		try {
			double amount = Double.parseDouble(toks.next());
			if(account.withdraw(amount)) {
				System.out.println(String.format(msgWithdrawSuccesfully, amount, account.getBalance()));
			} else {
				System.out.println(String.format(msgWithdrawNotSuccesfully, amount));
			}
		} catch (NumberFormatException e) {
			System.out.println("Non e` un numero!");
		}
	}
	private static void addInterest(Scanner toks) {
		try {
			double perc = Double.parseDouble(toks.next());
			double amount = (perc / 100) * account.getBalance();
			if(account.deposit(amount)) {
				System.out.println(String.format(msgInterestSuccesfully, perc, account.getBalance()));
			} else {
				System.out.println(String.format(msgInterestNotSuccesfully, perc));
			}
		} catch (NumberFormatException e) {
			System.out.println("Non e` un numero!");
		}
	}
}
