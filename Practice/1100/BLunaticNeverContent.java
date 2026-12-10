import java.io.*;
import java.util.*;
 
public class BLunaticNeverContent {
    public static int gcd(int a, int b){
      if(b==0){
        return a;
      }
      return gcd(b,a%b);
    }
    public static void main(String[] args)throws Exception{
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int t = Integer.parseInt(br.readLine());
      while(t-- > 0){
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr1 = new int[n];
        for(int i = 0;i<n;i++){
          arr1[i] = Integer.parseInt(st.nextToken());
        }
        if(n==1){
          System.out.println(0);
          continue;
        }
        int[] arr2 = new int[n/2];
        int k = 0;
        int low = 0, high = n-1;
        while(low<high){
          arr2[k++] = Math.abs(arr1[low++]-arr1[high--]);
        }
        int ans = arr2[0];
        for(int i = 1;i<k;i++){
          ans = gcd(ans,arr2[i]);
        }
        System.out.println(ans);
      }
    }
}

/*
Codeforces: 1826B - Lunatic Never Content
https://codeforces.com/problemset/problem/1826/B
*/