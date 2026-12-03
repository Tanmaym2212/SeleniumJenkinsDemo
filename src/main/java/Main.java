
public class Main {
	public static void main(String[] args) {
		String str1 = "ABCABC";
		String str2 = "ABC";
	System.out.println(findstr(str1,str2));	
		
		
		 
	}
	public static String findstr(String str1, String str2) {
		int i =0;
		while() {
			if(str1.charAt(i) == str2.charAt(i)) {
				i++;
			}else if(str1.charAt(0)==str1.charAt(i)){
				
				return str1.substring(0,i);
			}else {
				return " ";
			}
			
	}

	
	}
}
