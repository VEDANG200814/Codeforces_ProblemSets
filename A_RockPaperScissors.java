//Solution to Problem 48A
import java.util.*;
public class A_RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String F=sc.next(),M=sc.next(),S=sc.next();
        int fs=0,ms=0,ss=0;
        switch (F){
            case "rock"->fs=1;
            case "paper"->fs=2;
            case "scissors"->fs=3;
        }
        switch (M){
            case "rock"->ms=1;
            case "paper"->ms=2;
            case "scissors"->ms=3;
        }
        switch (S){
            case "rock"->ss=1;
            case "paper"->ss=2;
            case "scissors"->ss=3;
        }
        if((fs==1&&ms==1&&ss==2)||(fs==3&&ms==3&&ss==1)||(fs==2&&ms==2&&ss==3))
        System.out.println("S");
        else if((ss==1&&ms==1&&fs==2)||(ss==3&&ms==3&&fs==1)||(ss==2&&ms==2&&fs==3))
        System.out.println("F");
        else if((fs==1&&ss==1&&ms==2)||(fs==3&&ss==3&&ms==1)||(fs==2&&ss==2&&ms==3))
        System.out.println("M");
        else
        System.out.println("?");
        sc.close();
    }
}
