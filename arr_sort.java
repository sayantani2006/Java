import java.util.*;

class Selection
{
    	public static void main(String args[])
	{
        	int arr[] = new int[10];
        	Scanner sc = new Scanner(System.in);

        	System.out.println("Enter 5 numbers:");

        	for (int i = 0; i < 5; i++)
		{
            		System.out.print("Enter number " + (i + 1) + ": ");
            		arr[i] = sc.nextInt();
        	}
		System.out.println("\nArray before Bubble Sort:");
        	for (int i = 0; i < 5; i++)
		{
            		System.out.println("The " + (i+1) + " element of the array is :" + arr[i]);
        	}

        	// Bubble Sort
        	for (int i = 0; i < 5 - 1; i++)
		{
            		for (int j = 0; j < 5 - 1 - i; j++)
			{
                		if (arr[j] > arr[j + 1])
				{
                    			int temp = arr[j];
                    			arr[j] = arr[j + 1];
                    			arr[j + 1] = temp;
                		}
            		}
        	}

        	System.out.println("\nArray after Bubble Sort:");
        	for (int i = 0; i < 5; i++)
		{
            		System.out.println("The " + (i+1) + " element of the array is :" +  arr[i]);
        	}

        	// Linear Search
        	System.out.print("\nEnter the element to search: ");
       		int k = sc.nextInt();

        	int flag = 0;

       		for (int i = 0; i < 5; i++)
		{
            		if (k == arr[i])
			{
                		System.out.println("Element found at position: " + (i + 1));
                		flag = 1;
                		break;
            		}
        	}

        	if (flag == 0)
		{
            		System.out.println("Element not found.");
        	}
    	}
}
