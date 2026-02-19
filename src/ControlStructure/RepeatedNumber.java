package ControlStructure;

public class RepeatedNumber {

	public static void main(String[] args) {
		int num=1123345;
		int[] count=new int[10];
		while(num>0)
		{
			int digit =num % 10;
			count[digit]++;
			num=num/10;
			
		}
System.out.println("Repeated digits are:");
for(int i=0;i<10;i++) {
	if (count[i]>1){
		System.out.println(i);
	}
}
	}

}
