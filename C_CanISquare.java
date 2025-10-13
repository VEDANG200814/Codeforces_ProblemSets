// 1915C
import java.util.*;

public class C_CanISquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String a[] = new String[t];
        for (int i = 0; i < t; i++) {
            long n = sc.nextInt();
            long s = 0;
            for (int j = 1; j <= n; j++) 
                s += sc.nextLong();
            if (Math.sqrt(s) == (long) Math.sqrt(s))
                a[i] = "YES";
            else
                a[i] = "NO";
        }
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}
