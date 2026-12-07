import java.io.*;
import java.util.*;

public class ARaisingBacteria{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int x = Integer.parseInt(br.readLine());
        int count = 1;
        int n = 1;
        while(n<x){
            if((n<<1)>x){
                x = x-n;
                n = 1;
                count++;
            }else{
                n = n<<1;
            }
        }
        System.out.println(count);
    }
}

/*
Codeforces: 579A - Raising Bacteria
https://codeforces.com/problemset/problem/579/A
*/

/*
Another approch 
Brian Kernighan's algorithm:
int count = 0;

while(x > 0){
    x = x & (x - 1);
    count++;
}

System.out.println(count);
This removes the rightmost set bit in every iteration.

*/