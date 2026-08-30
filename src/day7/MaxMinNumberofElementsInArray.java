package day7;

public class MaxMinNumberofElementsInArray {

	public static void main(String[] args) {
		// Finding odd and even numbers in array
		
//		int a[]= {10, 23, 30, 47, 50};
//		for(int x : a)
//		{
//			if(x % 2 == 0)
//			{
//				System.out.println("Even numbers: " + x);
//			}
//			else
//			{
//				System.out.println("Odd Numbers: " + x);
//		}
//	}
		
//		Finding the max number in array
//		int a[] = {100, 500, 80, 900, 10};
//		int max = a[0];
//		for(int i = 0; i <= a.length - 1; i++)
//		{
//			if(a[i] >= max) {
//				max = a[i];
//			}
//		}
//		
//		System.out.println("The greatest number in array is: " + max);

		
//		Finding the lowest number in an array
		
		int a[] = {100, 500, 80, 900, 10};
		int min = a[0];
		
		// Normal Loop
		
//		for (int i = 0; i <= a.length -1 ; i++) {
//			if(a[i] <= min) {
//				min = a[i];
//			}
//		}
//		
//		System.out.println("The minimum number in an array is: " + min);
		
//		Enhanced Loop
		
		for (int x: a) {
			if(x <= min)
			{
				min = x;
			}
		}
		System.out.println(min);
	}

}
