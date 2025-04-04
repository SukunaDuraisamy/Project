package Package;


public class String1 {

	public static void main(String[] args) {
		StringBuffer str = new StringBuffer("I work with mphasis at Bangalore");
		int count = str.length();
		int letter = 0;
		int word =0;
		System.out.println(count);
		int n = 0;
	
		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			if(ch == ' ')
			{
				continue;
			}
			else
			{
				word++;
			}
		}
	System.out.println("Words: "+word);

}
}