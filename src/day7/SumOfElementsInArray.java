package day7;

public class SumOfElementsInArray {

	public static void main(String[] args) {

		// Sum of the numbers in an array

		int a[] = {10, 25, 20, 50, 15};
		int sum = a[0];
		for(int i = 1; i <= a.length - 1; i++)
		{
			sum+=a[i];
		}
		
		System.out.println(sum);
		
		
		
		
	}

}
