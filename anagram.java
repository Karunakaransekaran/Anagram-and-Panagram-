import java.util.*;
public class anagram
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine().toLowerCase();
		String str2 = sc.nextLine().toLowerCase();
		int freq[]=new int[26];
		for(int i=0;i<str1.length();i++){
		    if(str1.charAt(i)>='a' && str1.charAt(i)<='z'){
		        freq[str1.charAt(i)-'a']++;
		    }
		}
		for(int i=0;i<str2.length();i++){
		    if(str2.charAt(i)>='a' && str2.charAt(i)<='z'){
		        freq[str2.charAt(i)-'a']--;
		    }
		}
		for(int a:freq){
		    if(a!=0){
		        System.out.println("not anagram");
		        return;
		    }
		}
		System.out.println("Anagram");
		
	}
}
