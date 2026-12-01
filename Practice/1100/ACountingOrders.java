import java.io.*;
import java.util.*;

public class ACountingOrders {
    public static void main(String[] args)throws Exception {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int t = Integer.parseInt(br.readLine());
      while(t-- > 0){
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringTokenizer stt = new StringTokenizer(br.readLine());
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i = 0;i<n;i++){
          a[i] = Integer.parseInt(st.nextToken());
          b[i] = Integer.parseInt(stt.nextToken());
        }
        long ans = 1;
        long mod = 1000000007L;
        Arrays.sort(a);
        Arrays.sort(b);
        for(int i = 0;i<n;i++){
          if(a[i]<=b[i]){
            ans = 0;
            break;
          }
          int low = i, high = n-1, index = low;
          while(low <= high){
            int mid = low + (high-low)/2;
            if(b[mid]<a[i]){
              low = mid+1;
              index = mid;
            }else{
              high = mid-1;
            }
          }  
          long dif = index-i+1;
          ans = (ans*dif)%mod;
        }
        System.out.println(ans);
      }
    }
}

/*
Codeforces: 1827A - Counting Orders
https://codeforces.com/problemset/problem/1827/A
*/