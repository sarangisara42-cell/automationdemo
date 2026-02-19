package ControlStructure;

public class WhileLoopPg {

	public static void main(String[] args) {
		// While loop print 1-10
		int i=1;
		 while (i<=10) {
			 System.out.println(i);
			 i++;
		 }

		 //reverse print 6534-4356
		 
		 
		 int n=6534;
		 int rem=0;
		 int rev=0;
		 while (n>0)
		 {
			 rem=n%10;
			 rev=rev*10+rem;
			 n=n/10;
			 }
		 System.out.println("Reversed number="+rev);
	}

}
