package JavaPrograms;

public class ReplaceAlternateLettersWithNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Korada Lavanya";
	    String result="";
	   int num=1;
		
		for(int i=0;i<str.length();i++)
		{
		    if(i%2==1)
			{
				result +=num;
				num++;
			}	
				else
					
				result +=str.charAt(i);
			
		}

		   System.out.println(result);
      
	}
}


