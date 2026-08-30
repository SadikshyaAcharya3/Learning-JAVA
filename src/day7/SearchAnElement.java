package day7;

public class SearchAnElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num[] = {200, 300, 100, 700, 900, 30, 32};
		int expectedNum = 90;
//		boolean isFound = false;
//		
//		for (int i = 0; i < num.length; i++)
//		{
//			if(num[i] == expectedNum)
//			{
//				System.out.println("Element Found!!!");
//				isFound = true;
//				break;
//			}
//		}
//		
//		if(!isFound) {
//			System.out.println("Element Not Found");
//		}
//		
//		if(isFound == false) {
//			System.out.println("Element Not Found");
//		}
	
		
		
		boolean isFound = false;
		for(int x : num)
		{
			if(x == expectedNum) {
				System.out.println("Num Found!!!");
				isFound = true;
				break;
			}
			
		}
		if(!isFound) {
			System.out.println("Num Not Found!!!");
		}
		
	}

}
