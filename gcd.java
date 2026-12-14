import java.util.*;
class GCD{
	public static void main(String args[])
	{
	int i,a,gcd=1;
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the first number");
	int n=sc.nextInt();
	System.out.print("Enter the second number");
	int m=sc.nextInt();
	if(n<m)
			 a=n;
	else
			a=m;
	for(i=1;i<=a;i++){
		if((n%i==0) && (m%i==0))
		{
		gcd=i;
		}
	}
	System.out.print("The GCD no is:"+gcd);
	}
}
