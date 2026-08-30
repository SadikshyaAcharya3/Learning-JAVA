package day6;

public class Assignment {

	public static void main(String[] args) {
		// Reversing a number
		
		int num = 1234;
		int reversed = 0;
		while( num != 0)
		{
			int digit = num % 10;
			reversed = reversed * 10 + digit;
			num /= 10;
		}
		System.out.println(reversed);

	}

}
