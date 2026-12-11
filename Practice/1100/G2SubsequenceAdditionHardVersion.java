import java.io.*;
import java.util.*;
 
public class G2SubsequenceAdditionHardVersion {
    public static void main(String[] args)throws Exception{
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int t = Integer.parseInt(br.readLine());
      while(t-- > 0){
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
          arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);
        if(arr[0]!=1){
          System.out.println("NO");
          continue;
        }
        long sum = 1;
        String ans = "YES";
        for(int i = 1;i<n;i++){
          if(arr[i]>sum){
            ans = "NO";
            break;
          }
          sum += arr[i];
        }
        System.out.println(ans);
      }
    }
}

/*
Codeforces: 1807G2 - Subsequence Addition (Hard Version)
https://codeforces.com/problemset/problem/1807/G2
*/