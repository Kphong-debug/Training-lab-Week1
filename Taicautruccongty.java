package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Taicautruccongty {
    static int[] par, next, treeSize;
    
    static int Find_Set(int u){
        if (u == par[u]) return u;
        return par[u] = Find_Set(par[u]);
    }

    static void Union_Set(int u, int v){
        u = Find_Set(u);
        v = Find_Set(v);

        if (u == v) return;
        if (treeSize[u] < treeSize[v]){
            int mid = u;
            u = v;
            v = mid;
        }

        par[v] = u;
        treeSize[u] += treeSize[v];
    }

    static int Find_Next(int u){
        if (u == next[u]) return u;
        return next[u] = Find_Next(next[u]);
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        int numEmployee = inp.nextInt();
        int numQuery = inp.nextInt();
        par = new int[numEmployee + 2];
        next = new int[numEmployee + 2];
        treeSize = new int[numEmployee + 2];
        for (int i = 1; i <= numEmployee; i++) {
            par[i] = next[i] = i;
            treeSize[i] = 1;
        }

        while (numQuery-- > 0){
            int typeQuery = inp.nextInt(), x = inp.nextInt(), y = inp.nextInt();
            if (typeQuery == 1){
                if (x > y){
                    int mid = x;
                    x = y;
                    y = mid;
                }
                Union_Set(x, y);
            }
            else if (typeQuery == 2){
                x = Find_Set(x);
                while (x < y){
                    Union_Set(x, x + 1);
                    next[x] = Find_Next(x + 1);
                    x = next[x];
                }
            }
            else{
                if (Find_Set(x) == Find_Set(y))
                    out.println("YES");
                else 
                    out.println("NO");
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
