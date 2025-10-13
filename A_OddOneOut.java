
//Solution to problem 1915A
import java.util.*;

public class A_OddOneOut {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int arr[][] = new int[t][3];
        for (int i = 0; i < t; i++) {
            for (int j = 0; j < 3; j++)
                arr[i][j] = sc.nextInt();
        }
        for (int i = 0; i < t; i++) {
            if(arr[i][0]==arr[i][1])
            System.out.println(arr[i][2]);
            else if(arr[i][0]==arr[i][2])
            System.out.println(arr[i][1]);
            else
            System.out.println(arr[i][0]);
        }
    }
}