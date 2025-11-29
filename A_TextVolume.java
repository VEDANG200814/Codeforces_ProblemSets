//837A
import java.util.*;
public class A_TextVolume {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        sc.nextLine();
        String s="",sent=sc.nextLine()+" ";
        StringTokenizer ss=new StringTokenizer(sent);
        int c=0,max=0,cc=ss.countTokens();
        for (int i = 1; i <= cc; i++) {
            s=ss.nextToken();c=0;
            for (int j = 0; j < s.length(); j++) 
            if(Character.isUpperCase(s.charAt(j)))
            c++;
            if(c>max)
            max=c;
        }
        System.out.println(max);
    }
}
