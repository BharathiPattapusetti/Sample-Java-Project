package JavaPrograms;

public class ReplaceVowelsWithNumbers {

	public static void main(String[] args) {
		String str="Korada Lavanya";
	    char [] ch=str.toCharArray();
		
		
		for(int i=0;i<str.length();i++)
		{
			if(ch[i]=='a')
				ch[i]='1';
			
			else if(ch[i]=='e')
				ch[i]='2';
			
			else if(ch[i]=='i')
				ch[i]='3';
			
			else if(ch[i]=='o')
				ch[i]='4';
			
			else if(ch[i]=='u')
				ch[i]='5';
			
		}

		   System.out.println(ch);
      
	}

}
