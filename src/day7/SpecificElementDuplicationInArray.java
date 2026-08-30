package day7;

public class SpecificElementDuplicationInArray {

	public static void main(String[] args) {

		int num[] = {100, 300, 200, 100, 600, 900, 900, 800};
		int count = 0;
		int firstNum = 100;
		
		for(int i = 0; i < num.length; i++)
		{
			if(firstNum == num[i]) {
				count+=1;
			}
		}
		System.out.println( firstNum + " is repeated " + count + " times!");
	}

}
