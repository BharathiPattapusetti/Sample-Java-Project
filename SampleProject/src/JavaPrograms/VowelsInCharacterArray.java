package JavaPrograms;

public class VowelsInCharacterArray {

	public static void main(String[] args) {
		char [] ch= {'a','u','d','i','o'};

		/*for(int i=0;i<ch.length;i++)
		{
			if(ch[i]=='a'||ch[i]=='e'|| ch[i]=='o'|| ch[i]=='u'||ch[i]=='i')
			{
				System.out.println(ch[i]);
			}

		}*/
		for(char chr:ch)
		{
			if(chr=='a' ||chr=='e'|| chr=='o'|| chr=='u'||chr=='i')
			{
				System.out.println(chr);
			}
				
		}

	}

}
