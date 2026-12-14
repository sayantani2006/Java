import java.util.*;

class Fact{
	public static void main(String args[])
	{
	int fact=1,i,n;
	Scanner sc=new Scanner(System.in);

	System.out.print("ENter the number");
	n=sc.nextInt();


	for(i=1;i<=n;i++)
		fact=fact*i;
	System.out.println("Factorial is"+fact);
	}

}
