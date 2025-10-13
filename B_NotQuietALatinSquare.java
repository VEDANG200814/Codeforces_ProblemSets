
//Solution to problem 1915B
import java.util.*;

public class B_NotQuietALatinSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String s = "ABC", a = "";
        char r[] = new char[t];
        for (int i = 0; i < t; i++) {
            for (int k = 0; k < 3; k++) {
                    a = sc.next();
                for (int j = 0; j < 3; j++) {
                    if (a.indexOf(s.charAt(j)) == -1 && s.charAt(j) != ' ')
                        r[i] = s.charAt(j);
                }
            }
        }
        for (int i = 0; i < r.length; i++) {
            System.out.println(r[i]);
        }
    }
}