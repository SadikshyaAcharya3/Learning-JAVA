package day6;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		// Declare the array
		
//		 Approach 1:
		
//		int a[][] = new int [3][2];
//		
//		a[0][0] = 100;
//		a[0][1] = 200;
//		
//		a[1][0] = 300;
//		a[1][1] = 400;
//
//		a[2][0] = 500;
//		a[2][1] = 600;
		
		
		
//		 Approach 2:
		
	int a[][]= {
			{10, 20}, 
			{30, 40}, 
			{50, 60}
			};
	
////	 Find the size of an array
//	System.out.println("Length of rows: " + a.length);
//	System.out.println("Length of columns: " + a[0].length);
	
	
		
//		How to read the single value from an array:
		
//		System.out.println(a[1][1]); // 40
//		System.out.println(a[2][0]); // 50
		
//		normal for loop
		
//		 i is representing row.
//		 j is representing column.
		
//		for(int i = 0; i <= 2; i++) {
//			for(int j = 0; j <=1; j++)
//			{
//				System.out.print(a[i][j] + " ");
//			}
//			System.out.println();
//		}
	
//	 Enhanced loop
	for(int[] x: a) {
		for (int y : x) {
			System.out.print(y + " ");
		}
		System.out.println();
		}
	
	
//		
	
	}

}
