import java.util.*;
public class panagram
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine().toLowerCase();
		int freq[]=new int[26];
		if(str.length()<26){
		    System.out.println("not panagram");
		    return;
		}
		for(int i=0;i<str.length();i++){
		    if(str.charAt(i)>='a' && str.charAt(i)<='z'){
		        int index=str.charAt(i)-'a';
		        freq[index]++;
		    }
		}
		for(int i=0;i<26;i++){
		    if(freq[i]==0){
		        System.out.println("no panagram");
		        return;
		    }
		}
		
		System.out.println("panagram");
	}
}