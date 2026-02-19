package ControlStructure;

public class ArmStrongNum {

	public static void main(String[] args) {
		// Armstrong Number 153
		int num = 153;
		int temp=num;
		int rem=0;
		int sum=0;
		
		while(num>0) {
			rem=num%10;
			sum=sum+rem*rem*rem;
			num=num/10;
			}
		if(temp==sum ) {
			System.out.println( "Entered is an armstrong number");
		}else {
			System.out.println( "Entered is not an armstrong number");
		}

	}

}
