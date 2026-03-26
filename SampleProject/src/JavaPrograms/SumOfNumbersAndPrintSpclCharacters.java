package JavaPrograms;

public class SumOfNumbersAndPrintSpclCharacters {

	public static void main(String[] args) {
      char [] str= {'1','$','h','3','2'};
      int sum=0;
      for(char ch: str)
      {
    	  if(Character.isDigit(ch))
    		  sum+=Integer.parseInt(String.valueOf(ch));
    	
    		  else if(!Character.isLetterOrDigit(ch))
    			  System.out.println(ch);
      }
         System.out.println(sum);
	}

}
