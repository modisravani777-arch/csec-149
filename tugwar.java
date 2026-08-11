import java.util.Scanner;
class tugwar{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] w = new int[n];
            int total = 0;
            for(int i = 0; i < n; i++) {
                w[i] = sc.nextInt();
                total += w[i];
            }
            int p = n / 2;
            boolean[][] dp = new boolean[p + 1][total + 1];
            dp[0][0] = true;
            for(int wei : w) {
                for(int k = p; k > 0; k--) {
                    for(int sum = total; sum >= wei; sum--) {
                        if(dp[k - 1][sum - wei])    dp[k][sum] = true;
                    }
                }
            }
            int minDiff = Integer.MAX_VALUE;
            int t1 = 0;
            for(int sum = 0; sum <= total; sum++) {
                if(dp[p][sum]) {
                    int t2 = total - sum;
                    int diff = Math.abs(sum - t2);
                    if(diff < minDiff) {
                        diff = minDiff;
                        t1 = sum;
                    }
                }
            }
            int t2 = total - t1;
            System.out.println(Math.min(t1,t2) + " " + Math.max(t1,t2));
            if(t > 0)   System.out.println();
        }
    }
}