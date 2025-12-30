package A5DP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

//        프로그래머스 : 멀리 뛰기

//        계단 오르기 : 백준
public class A01계단관련 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[] dp = new int[N+1];
        int[] ad = new int[N+1];

        for (int i = 1; i <=N; i++) {
            ad[i] = Integer.parseInt(br.readLine());

        }


        dp[1] = ad[1];
        dp[2] = ad[1] + ad[2];
        if (N == 1) {
            System.out.println(ad[1]);
            return;
        }
        if (N ==2 ){
            System.out.println(ad[1]+ad[2]);
            return;
        }
        for (int i = 3; i <= N; i++) {
            dp[i] = Math.max(dp[i-2]+ad[i],dp[i-3]+ad[i]+ad[i-1]);


        }
        System.out.println(dp[N]);
    }
}
