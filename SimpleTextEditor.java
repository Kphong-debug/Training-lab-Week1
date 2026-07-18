package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;
import java.util.StringTokenizer;

public class SimpleTextEditor {

    static Deque<String> stack;

    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        int numQuery = inp.nextInt();
        stack = new ArrayDeque<>();

        StringBuilder text = new StringBuilder();

        while (numQuery-- > 0) {
            int typeQuery = inp.nextInt();
            //out.println(new String(text.substring(1, text.length() - 1)));
            if (typeQuery == 1){
                stack.push(text.toString());
                text.append(inp.next());
            }
            else if (typeQuery == 2){
                stack.push(text.toString());
                text.delete(text.length() - inp.nextInt(), text.length());
            }
            else if (typeQuery == 3) {
                int pos = inp.nextInt();
                out.println(text.charAt(pos - 1));
            }
            else text = new StringBuilder(stack.pop());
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
            while(str == null || !str.hasMoreElements()){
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
