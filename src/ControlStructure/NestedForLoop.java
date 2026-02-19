package ControlStructure;

public class NestedForLoop {

	public static void main(String[] args) {
	for (int i=1;i<=3;i++){
		for(int j=1;j<=3;j++){
		System.out.print("*");
	}
System.out.println();
	}
	int rows =4;
	for (int i=1;i<=rows;i++){
		for(int j=1;j<=i;j++){
		System.out.print("*");
	}
System.out.println();
	}
	int num=0;
	for (int i=1;i<=rows;i++){
		for(int j=1;j<=i;j++){
		System.out.print(num);
		num++;
	}
System.out.println();
	}
	}

}
