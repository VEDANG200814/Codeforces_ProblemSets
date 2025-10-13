//Solution to Problem 71A
import java.util.*;
public class A_WayTooLongWords {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();String words[]=new String[t],results[]=new String[t];
        for (int i = 0; i < t; i++)
            words[i]=sc.next();
        for (int i = 0; i < t; i++) {
            int l=words[i].length();
            if(l>10)
                results[i]=""+words[i].charAt(0)+(l-2)+words[i].charAt(l-1);
            else
                results[i]=words[i];
        }
        for (int i = 0; i < t; i++) 
            System.out.println(results[i]);
    }
}
