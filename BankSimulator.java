import java.io.FileWriter;
import java.io.IOException;

class BankAccount1 {
	private int balance;
	BankAccount1(int balance){
		this.balance=balance;
	}
	private void logTransactions(String message) {
		try (FileWriter writer =new FileWriter("transactions.txt",true)){
			writer.write(message+"\n");
		}catch(IOException e) {
			System.out.println("Loggin failed"+e.getMessage());
		}
	
}
	public synchronized void deposit(String name,int amount) {
		balance+=amount;
		String msg=name +" deposited "+amount+". Balance is : "+balance;
		System.out.println(msg);
		logTransactions(msg);
		notifyAll();
	}
	public synchronized void withdraw(String name,int amount) {
		
	
		while(balance<amount) {
			String msg=name + "  is waiting to withdraw.Insufficient Balance.Kindly check Balance";
			System.out.println(msg);
			logTransactions(msg);
			try {
				wait();
			}catch(InterruptedException e) {
				System.out.println(e);
			}
		}
			balance-=amount;
			
			String msg="Amount "+amount+" withdrawed Successfully by "+name+" balance is "+balance;
		System.out.println(msg);
		logTransactions(msg);
		
	}
	public synchronized int getBalance() { return balance; }
}
	
class User implements Runnable{
	BankAccount1 account;
	String name;
	
	User(BankAccount1 account,String name){
		this.account=account;
		this.name=name;
	}
	public void run() {
		for(int i=0;i<5;i++) {
			account.deposit(name, 1000);
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				System.out.println(e);
			}
			account.withdraw(name,1500);
			try {
				Thread.sleep(400);
				
			}catch(InterruptedException e){
				System.out.println(e); 
			}
			  account.deposit(name, 500);
		}
		
			
		
	}
}
public class BankSimulator {
public static void main(String[] args) {
	BankAccount1 account=new BankAccount1(2000);
	Thread t1=new Thread(new User(account,"Arun"));
	Thread t2=new Thread(new User(account,"Deepa"));
	Thread t3=new Thread(new User(account,"Nadira"));
	t1.start();
	t2.start();
	t3.start();
	try { 
		t1.join();
		t2.join();
		t3.join();
		} catch (InterruptedException ignored) {}
	System.out.println(" Final Balance: " + account.getBalance());
	
}
}
