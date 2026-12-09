import java.io.*;
import java.util.*;

public class BSortTheSubarray{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[n];
            int[] arrr = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            StringTokenizer stt = new StringTokenizer(br.readLine());
            int count = 1, maxCount = 1;
            int start = 1, end = 1;
            for(int i = 0;i<n;i++){
                arr[i] = Integer.parseInt(st.nextToken());
                arrr[i] = Integer.parseInt(stt.nextToken());
            }
            boolean flag = false;
            if(arrr[0]!=arr[0]){
                flag = true;
            }
            for(int i = 1;i<n;i++){
                if(arrr[i]>=arrr[i-1]){
                    if(arrr[i]!=arr[i]){
                        flag = true;
                    }
                    count++;
                }else{
                    if(maxCount <= count && flag){
                        maxCount = count;
                        end = i;
                        start = i-count+1;
                    }
                    count = 1;
                    if(arr[i]!=arrr[i]){
                        flag = true;
                    }else{
                        flag = false;
                    }
                }
            }
            if(maxCount <= count && flag){
                maxCount = count;
                end = n;
                start = n-count+1;
            }
            System.out.println(start + " " + end);
        }
    }
}

/*
Codeforces: 1821B - Sort the Subarray
https://codeforces.com/problemset/problem/1821/B
*/