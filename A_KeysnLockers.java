//2295A
import java.util.*;
public class A_KeysnLockers{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        int r[]=new int[t];
        for(int i=0;i<t;i++){
        int n=sc.nextInt(),c=16;
        for (int j = 1; j <= n; j++) {
            int nn=sc.nextInt();
            for (int k = 1; k <= nn; k++) {
            if(nn==k){
                if((k%3==0||k%3==1)&&nn<c)
                    c=nn;
            }
        }
        }
        if(c!=16)
        r[i]=c;
    else
        r[i]=-1;
        }
        for (int i = 0; i < r.length; i++) {
            System.out.println(r[i]);
        }
    }
}