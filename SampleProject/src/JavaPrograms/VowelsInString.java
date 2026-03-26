package JavaPrograms;

public class VowelsInString {

	public static void main(String[] args) {
    String str="Bharathi lakshmi";
    str=str.toLowerCase();
    
    for(int i=0;i<str.length();i++)
    {
     char ch=str.charAt(i);
     if(ch=='a'||ch=='e'|| ch=='o'|| ch=='i'|| ch=='u')
     {
    	System.out.println(ch);
     }
      
    }
	}
}
