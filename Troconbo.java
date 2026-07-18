package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Troconbo {
    static int[] par;
    static int[] treeSize;
    static int[] numCow, currentRootCow;

    static int Find_Set(int u){
        
        if (u == par[u]) return u;
        int root = Find_Set(par[u]);
        currentRootCow[u] += currentRootCow[par[u]];
        return par[u] = root;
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
        currentRootCow[v] = numCow[u] - numCow[v];
    }

    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numVertices = inp.nextInt();
        int numQuery = inp.nextInt();

        par = new int[numVertices + 1];
        treeSize = new int[numVertices + 1];
        numCow = new int[numVertices + 1];
        currentRootCow = new int[numVertices + 1];

        for (int i = 1; i <= numVertices; i++) {
            par[i] = i;
            treeSize[i] = 1;
            numCow[i] = 0;
            currentRootCow[i] = 0;
        }

        while (numQuery-- > 0) {
            String typeQuery = inp.next();

            if (typeQuery.equals("join")){
                int u = inp.nextInt();
                int v = inp.nextInt();
                Union_Set(u, v);
            }
            else if (typeQuery.equals("add")){
                int u = inp.nextInt();
                int root = Find_Set(u);
                int c = inp.nextInt();
                numCow[root] += c;
            }
            else{
                int u = inp.nextInt();
                int root = Find_Set(u);
                out.println(numCow[root] - currentRootCow[u]);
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
