package day4;

public class NestedIfElse {

	public static void main(String[] args) {
		// 
		
		if(false) // false 
		{
			if(false)  // true - abc   // false - xyz
			{
				System.out.println("abc");
			}
			else
			{
				System.out.println("xyz");
			}
		}
		else 
		{
			System.out.println("123");
		}

	}

}
