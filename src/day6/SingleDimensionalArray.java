package day6;

public class SingleDimensionalArray {

	public static void main(String[] args) {

		//	Declaring the array	
		
		
//		 Approach 1:
		/*
		int a[] = new int[5];
		
//		 Assignment
		
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 400;
		a[4] = 500;
		
		*/
		
		
//		Approach 2:
//		 Initialization, declaration
		
//		int a[]= {100, 200, 300, 400, 500};
		
		
		
//		int a[]= {100, 200, 300, 400, 500};
		
//		find the length of an array
//		System.out.println("Length of an array" + a.length);
//		
//		read specific data from array
//		
//		System.out.println(a[0]);
		
//		int a[]= {};
//		System.out.println(a.length);
		
//		 Normal For Loop
		
		int a[]= {100, 200, 300, 400, 500};
		
//		for(int i = 0; i <= 4; i++)
//		{
//			System.out.println(a);
//		}
		
//		for(int i = 0; i <= a.length - 1; i++)
////			{
//				System.out.println(a[i]);
////			}
///
///
//      for(int i = 0; i < a.length; i++) {
//    	  System.out.println(a[i]);
//      }
		
		for(int x : a) {
			System.out.println(x);
		}
	}

}
