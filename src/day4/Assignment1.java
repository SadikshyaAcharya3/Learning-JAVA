package day4;

public class Assignment1 {

	public static void main(String[] args) {
		 
//		int num1 = 20;
//		int num2 = 10;
//		
////		int num1 = 10;
////		int num2 = 20;
////		int num = num2 > num1? num1:num2;
////		System.out.println(num);
//		
//		if(num1 > num2) {
//			System.out.println(num1 + " is greater than num2");
//		}
//		else {
//			System.out.println(num2 + " is greater than num1");
//		}	
		
		String weekName = "Friday";
		switch(weekName) {
		case "Sunday":
			System.out.println("First Day Of The Week");
			break;
		case "Monday":
			System.out.println("Second Day Of The Week");
			break;
		case "Tuesday":
			System.out.println("Third Day Of The Week");
			break;
		case "Wednesday":
			System.out.println("Fourth Day Of The Week");
			break;
		case "Thursday":
			System.out.println("Fifth Day Of The Week");
			break;
		case "Friday":
			System.out.println("Sixth Day Of The Week");
			break;
		case "Saturday":
			System.out.println("Seventh Day Of The Week");
			break;
		default:
			System.out.println("Try Again!! Enter correct week day");
		}
		
	}
}
