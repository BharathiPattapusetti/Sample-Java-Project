package NewPackage;

public class NewClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String str= "Bharathi Lakshmi";
        String rev="";
        for(int i=str.length()-1;i>=0;i--)
        {
        	rev+=str.charAt(i);
        }
       System.out.println(rev);
	}
         
}
