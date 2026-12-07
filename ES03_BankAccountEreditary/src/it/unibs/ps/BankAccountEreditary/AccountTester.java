package it.unibs.ps.BankAccountEreditary;
public class AccountTester {
    public static void main(String[] args) { 
        BankAccount a = new BankAccount();
        testAccount(a);

        a = new SavingsAccount(.5);
        testAccount(a);

        a = new CheckingAccount();
        testAccount(a);
        
        a = new TimeDepositAccount(6, 0.5);
        testAccount(a);
    }
    
    private static void testAccount(BankAccount a) {
        System.out.println("\n********** Collaudo di " + a.getClass().getName()
                            +"**********");
        a.deposit(1000);
        System.out.println("Stato dopo Versamento:\n     " + a);
        a.withdraw(500);
        System.out.println("Stato dopo Prelievo:\n     " + a);
        BankAccount newa = null; 
        if(a instanceof TimeDepositAccount) {
        	TimeDepositAccount ta = (TimeDepositAccount) a;
        	for(int i = 0; i < 5; i++) {
        		ta.addInterest();
        	}
        	System.out.println("Conto corrente dopo 5 mesi:\n"+ta.toString());
        	ta.withdraw(100.00);
        	System.out.println("Saldo dopo penale: "+ta.getBalance());
        	ta.addInterest();
        	System.out.println("Conto corrente dopo 6 mesi:\n"+ta.toString());
        	ta.withdraw(100.00);;
        	newa = new TimeDepositAccount(ta.getBalance(), ta.getInterestRate(), ta.getMonthsLeft());
        }
        else if(a instanceof SavingsAccount)  {   
        	SavingsAccount sa = (SavingsAccount) a;
            sa.addInterest();
            System.out.println("Interessi fine mese:\n     " + a);
            newa = new SavingsAccount(sa.getBalance(), sa.getInterestRate()); 
        }
        else if (a instanceof CheckingAccount) {   
        	CheckingAccount ca = (CheckingAccount) a;   
            for (int i = 0; i < 5; i++)     //facciamo un po' 
                {   ca.deposit(100);        // di operazioni
                    ca.withdraw(100);       // a saldo nullo
                }
            System.out.println("Effettuate " + ca.getTransactionCount() +
                                " operazioni, di cui " + ca.FREE_TRANSACTIONS + 
                                " operazioni gratuite");
            ca.deductFees();
            System.out.println("Addebito operazioni:\n     " + a);
            newa = new CheckingAccount(ca.getBalance(),ca.getTransactionCount());
        }
        else {  
            newa = new BankAccount(a.getBalance());
            System.out.println();
        System.out.println("Stato attuale del conto a:\n     " +a);
        System.out.println("Stato del nuovo conto newa:\n     " +newa);
        System.out.println("Check di uguaglianza: " + a.equals(newa));
        a.transfer(100, newa);
        System.out.println("Stato del conto a dopo bonifico:\n     " +a);
        System.out.println("Stato del conto newa dopo bonifico:\n     "+newa);
        System.out.println("Check di uguaglianza: " + a.equals(newa));
        }
    }
}

