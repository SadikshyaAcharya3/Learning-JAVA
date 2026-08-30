package day6;

public class WhileLoopWithoutCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i = 1;
		
		while(true)
		{
			System.out.println("Hello" + i);
			i++;
			
			if(i == 10) {
				break ;
			}
		}

	}

}
