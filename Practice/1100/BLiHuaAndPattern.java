import java.io.*;
import java.util.*;
 
public class BLiHuaAndPattern{
    public static void main(String[] args)throws Exception{
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int t = Integer.parseInt(br.readLine());
      while(t-- > 0){
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
        int[][] matrix = new int[n][n];
        for(int i = 0;i<n;i++){
          st = new StringTokenizer(br.readLine());
          for(int j = 0;j<n;j++){
            matrix[i][j] = Integer.parseInt(st.nextToken());
          }
        }
        String ans = "YES";
        int low= 0,high = n-1;
        while(low<=high && ans.equals("YES")){
          for(int i =0;i<n;i++){
            if(matrix[low][i]!=matrix[high][n-i-1]){
              k--;
              matrix[low][i] = 0;
              matrix[high][n-i-1] = 0;
              if(k<0){
                break;
              }
            }
          }
          low++;
          high--;
        }
        if((k%2==0 && k>=0) || (n%2==1 && k>=0)){
          ans = "YES";
        }else{
          ans = "NO";
        }
        System.out.println(ans);
      }
    }
}

/*
Codeforces: 1797B - Li Hua and Pattern
https://codeforces.com/problemset/problem/1797/B
*/