package Package;

import java.util.ArrayList;

public class StrArray {

	public static void main(String[] args) {
		
		String str = "I Work with mphasis at Bangalore ";
		
		ArrayList<String> strg = new ArrayList<String>();
		
		StringBuilder sb = new StringBuilder();
		int pos = str.length();
		for(int i=0;i < pos ;i++)
		{
			char ch = str.charAt(i);
			if(ch != ' ')
			{
				sb.append(ch);
			}
			else
			{
				if(sb.length() >= 0)
				{
					strg.add(sb.toString());
					sb.setLength(0);
				}
			}
			
		}
		System.out.println(strg);
		

	}

}
