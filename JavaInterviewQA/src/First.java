import java.util.Scanner;

public class First {
	public void binaryConver(int number) {
		if(number==0) {
			System.out.println("Invalid Input");
		}
		String binay="";
		int original=number;
		while(number>0) {
			int rem=number%2;
			binay=rem+binay;
			number=number/2;
			
		}
		System.out.println(binay);
	}
	
	
	public static void main(String arg[]) {
		Scanner snc=new Scanner(System.in);
		System.out.println("Enter Any Number :");
		int number=snc.nextInt();
		First first=new First();{
			first.binaryConver(number);
}
			
	}

}
