package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class HinhChuNhatLonNhat {
    static int[] arr, rightLen, leftLen;
    static Deque<Integer> stack;

    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numTest = inp.nextInt();
        while (numTest-- > 0) {
            int arrSize = inp.nextInt();
            arr = new int[arrSize + 1];
            leftLen = new int[arrSize + 1];
            rightLen = new int[arrSize + 1];

            for (int i = 1; i <= arrSize; i++) arr[i] = inp.nextInt();
            for (int i = 1; i <= arrSize; i++) rightLen[i] = leftLen[i] = 0;

            stack = new ArrayDeque<>();
            for (int i = 1; i <= arrSize; i++){
                while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]) stack.pop();
                if (stack.isEmpty()) leftLen[i] = i;
                else leftLen[i] = (i - stack.peek());
                stack.push(i);
            }

            while(!stack.isEmpty())stack.pop();

            for (int i = arrSize; i >= 1; i--){
                while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]) stack.pop();
                if (stack.isEmpty()) rightLen[i] = (arrSize - i) + 1;
                else rightLen[i] = (stack.peek() - i);
                stack.push(i);
            }
            long ans = 0;
            for (int i = 1; i <= arrSize; i++){
                //out.println(rightLen[i] + " " + leftLen[i] + " " + arr[i]);
                ans = Math.max(ans, (rightLen[i] + leftLen[i] - 1) * 1L * arr[i]);
            }
            out.println(ans);
        }
        out.flush();
    }

    static class FastReader{
        BufferedReader reader;
        StringTokenizer str;

        FastReader(){
            reader = new BufferedReader(new InputStreamReader(System.in));
        }

        String next(){
            while (str == null || !str.hasMoreElements()) {
                try {
                    String line = reader.readLine();
                    if (line == null) return null;
                    str = new StringTokenizer(line);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return str.nextToken();
        }

        int nextInt(){
            return Integer.parseInt(next());
        }
    }
}
