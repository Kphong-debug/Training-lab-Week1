package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Bosses {
    static int[] par, dist, treeSize;
    
    static int Find_Set(int u){
        if (u == par[u]) return u;
        int root = Find_Set(par[u]);
        dist[u] += dist[par[u]];
        return par[u] = root;
    }
    static void Union_Set(int u, int v){
        u = Find_Set(u);
        v = Find_Set(v);

        if (u == v) return;
        par[v] = u;
        dist[v] = dist[u] + 1;
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        int numVertice = inp.nextInt(), numQuery = inp.nextInt();
        par = new int[numVertice + 1];
        dist = new int[numVertice + 1];
        treeSize = new int[numVertice + 1];

        for (int i = 1; i <= numVertice; i++){
            par[i] = i;
            dist[i] = 0;
            treeSize[i] = 1;
        }

        while(numQuery-- > 0){
            int typeQuery = inp.nextInt(); 
            if (typeQuery == 1){
                int u = inp.nextInt(), v = inp.nextInt();
                Union_Set(v, u);
            }
            else{
                int c = inp.nextInt();
                Find_Set(c);
                out.println(dist[c]);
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
