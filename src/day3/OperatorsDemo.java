package day3;

public class OperatorsDemo {

	public static void main(String[] args) {
		
//		 1. Arithmetic Operators  ( +, -, /, %, * )
		
		
		
		int a = 20, b = 10;
		System.out.println("The sum of a and b is: " + (a+b));
		
//        Concatenation + Addition
		
		System.out.println("Diff of a and b is: " + (a-b));
		System.out.println("Multiplication of a and b is: " + (a*b));
		System.out.println("Division of a and b is: " + (a/b));
		System.out.println("Modulo Division of a and b is: " + (a%b));
		
		// Different between / and %.    5 / 2 
//		Slash will return the quotient value
		
		int c = 5, d = 2;
		System.out.println(c / d);   // 2  : Quotient Value
		System.out.println(c % d);   // 1  : Remainder value
		
//		Relational / Comparison Operators: 
//		>, >=, <, <=, !=, ==
		
//		 Always returns boolean value 
		System.out.println(a > b);
		System.out.println(a < b);
		System.out.println(a <= b);
		System.out.println(a >= b);
		System.out.println(a != b);
		System.out.println(a == b);
		b = 20;
		System.out.println(a ==b );
		System.out.println(a <= b ); // true
		
		
		
		boolean res = a == b;
		System.out.println(res);
		
		
//		Relational operators works with two variables always
		
//		Logical Operators (Always returns boolean value) true / false
//		&& || !
	
		
//		 works between 2 boolean variables: 
		
		boolean x = true;
		boolean y = true;
		System.out.println(x && y);
		
		x = false;
		System.out.println(x && y);
		
		
		x = true;
		System.out.println(x && y);
		
		System.out.println(!x);
		
		boolean b1 = 10 > 20;
		System.out.println(b1);  // false
		
		boolean b2 = 20 > 10;
		System.out.println(b2); // true
		
		System.out.println(b1 && b2);
		System.out.println(b1 || b2);
		
		
		
		System.out.println((10 > 20) && (10 == 20));
		
		
		
//		Increment & Decrement Operators:  ++, --
		
			
		
		
		
		
		
	}

}
