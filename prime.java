import java.util.*;
class Prime{
	public static void main(String args[])
	{
	int i,flag=1;
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the number");
	int n=sc.nextInt();
	for(i=2;i<n;i++){
		if(n%i==0){
			flag=0;
			break;
			}
			}
	if(flag==0){
		System.out.print("Not prime");
	}
	else{
		System.out.print("prime");
}
}
}
