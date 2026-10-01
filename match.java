import java.util.Scanner;

public class match {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        String pattern = sc.nextLine();

        int n = str.length();
        int m = pattern.length();

        boolean[][] dp = new boolean[n + 1][m + 1];

        dp[0][0] = true;

        // * can match empty string
        for (int j = 1; j <= m; j++) {
            if (pattern.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                char s = str.charAt(i - 1);
                char p = pattern.charAt(j - 1);

                if (p == '*') {
                    // * matches zero characters OR one/more characters
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                }
                else if (p == '?' || p == s) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }

        System.out.println(dp[n][m] ? 1 : 0);
    }
}