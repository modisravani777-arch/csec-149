import java.util.Scanner;
public class gcd {
    static long x,y, ans;
    static void GCD(long a, long b) {
        if (b==0) {
            ans=a;
            x=1;
            y=0;
            return;
        }
        GCD(b,a%b);
        long temp=x;
        x=y;
        y=temp-(a/b)*y;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            long a=sc.nextLong();
            long b=sc.nextLong();
            GCD(a,b);
            System.out.println(x + " " + y + " " + ans);
    }
}
