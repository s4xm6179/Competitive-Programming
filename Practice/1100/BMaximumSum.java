import java.io.*;
import java.util.*;

public class BMaximumSum {
    public static void main(String[] args)throws Exception{
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int t = Integer.parseInt(br.readLine());
      while(t-- > 0){
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
          arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);
        long ans = 0;
        long sum = 0;
        int i = 0, j = 0;
        while(j<n-k){
          sum += arr[j++];
        }
        ans = sum;
        while(j<n){
          sum -= arr[i] + arr[i+1];
          sum += arr[j++];
          i+=2;
          ans = Math.max(ans,sum);
        }
        System.out.println(ans);
      }
    }
}

/*
Codeforces: 1832B - Maximum Sum
https://codeforces.com/problemset/problem/1832/B
*/