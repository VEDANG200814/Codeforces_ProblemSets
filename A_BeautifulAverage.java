//2162A
import java.util.*;
public class A_BeautifulAverage{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt(), r[]=new int[t];
        for (int i = 0; i < t; i++) {
            int n=sc.nextInt(),a[]=new int [n],max;
            for (int j = 0; j < a.length; j++) {
                a[j]=sc.nextInt();
            }max=a[0];
            for (int j = 0; j < a.length; j++) {
                if(max<a[j])
                max=a[j];
            }
            r[i]=max;
        }
        for (int i = 0; i < r.length; i++) {
            System.out.println(r[i]);
        }
        sc.close();
    }
}