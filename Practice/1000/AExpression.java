import java.io.*;
import java.util.*;

public class AExpression{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a = Integer.parseInt(br.readLine()), b = Integer.parseInt(br.readLine()), c = Integer.parseInt(br.readLine());
        int max = Math.max(a+b+c,a*b*c);
        max = Math.max(max,(a+b) * c);
        max = Math.max(max,a* (b+c));
        System.out.println(max);
    }
}

/*
Codeforces: 479A - Expression
https://codeforces.com/problemset/problem/479/A
*/