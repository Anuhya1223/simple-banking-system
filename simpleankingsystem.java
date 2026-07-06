
import java.util.Scanner;
class cdm{
	private int balance;
       cdm(){
       }
      // }
       cdm(int balance) {
	this.balance=balance;
	}
  void deposite(int a) {
	if(a>0) {
		this.balance=balance+a;
		System.out.println("deposited amount " +balance);
	}
		 
	
}
 void withdraw(int a) {
	if(a>0 && a<balance ) {
		this.balance=balance-a;
		
	}
	else {
		System.out.println("invalid");
	}
		
} 
void viewbalance() {
	 System.out.println(balance);
}

}
 class  current extends cdm{
		private int balance;

	    void cmd(int balance) {
		this.balance=balance;
		}
	  void deposite(int a) {
		if(a>0) {
			this.balance=balance+a;
			System.out.println("deposited amount " +balance);
		}
			 
		
	}
	 void withdraw(int a) {
		if(a>0 && a<balance ) {
			this.balance=balance-a;
			
		}
		else {
			System.out.println("invalid");
		}
			
	} 
	void viewbalance() {
		 System.out.println(balance);
	}

	}
	 
 
 public class simpleankingsystem {

	public static void main(String[] args) {
		cdm c=new cdm(0);
		current s=new current();
		Scanner sc=new Scanner(System.in);
		System.out.println("welcome to CDM machine");
		int ch;
		int an;
		 
		do {
		System.out.println("enter 1.deposite \n enter 2.withdraw \n enter 3.viewbalance \n enter 4.exit");
		 ch=sc.nextInt();
		 System.out.println("enter 1.saving account \n enter 2.current account ");
		 an=sc.nextInt();
		 
		 
		if(ch==1 && an==1) {
			System.out.println("enter amount");
			int a=sc.nextInt();
			c.deposite(a);
		}
		else if(ch==1 && an==2) {
			System.out.println("enter amount");
			int a=sc.nextInt();
			s.deposite(a);
		}
		
		else if(ch==2 && an==1) {
			System.out.println("enter amount");
			int a=sc.nextInt();
			c.withdraw(a);
		}
		else if(ch==2 && an==2) {
			System.out.println("enter amount");
			int a=sc.nextInt();
			s.withdraw(a);
		}
		else if(ch==3 && an==1) {
			 
			c.viewbalance();
		}
		else if(ch==3 && an==2) {
			 
			s.viewbalance();
		}
		
		}while(ch!=4);	

}}
