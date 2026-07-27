import java.util.Scanner;
public class Sequence{
    public static int seq(int n){
        int c=0;
        while(n!=1){
            if(n%2==0){
                n=n/2;
            }else{
                n=3*n+1;
            }
            c++;
        }
        return c+1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int ans=0;
        if(a>b){
            int temp=a;
            a=b;
            b=temp;
        }
        for(int i=a;i<=b;i++){
            ans=Math.max(ans,seq(i));
        }
        System.out.println(a+" "+b+" "+ans);
    }
}