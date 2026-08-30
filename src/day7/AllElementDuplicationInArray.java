package day7;

public class AllElementDuplicationInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int num []= {100, 200, 300, 400, 100, 300, 100};
		
		for(int x : num)
		{
			int count = 0;
			
			for(int y: num) {
				
				if(x == y) {
					count+=1;
				}
			}
			
            if (count > 1) {
                System.out.println(x + " is repeated " + count + " times.");
            }
		}
			
		
	
	
	}

}
