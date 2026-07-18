package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Moinguoidangroidi {
    static int[] right;
    
    static int find_set(int u){
        if (u == right[u]) return u;
        return right[u] = find_set(right[u]);
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numPerson = inp.nextInt(), numQuery = inp.nextInt();
        right = new int[numPerson + 2];
        
        for (int i = 1; i <= numPerson + 1; i++){
            right[i] = i;
        }

        while (numQuery-- > 0) {
            String typeQuery = inp.next();
            int pos = inp.nextInt();

            if (typeQuery.equals("-")){
                right[pos] = right[pos + 1];
            }
            else{
                int ans = find_set(pos);
                 if (ans == numPerson + 1) out.println(-1);
                 else out.println(ans);
            }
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
