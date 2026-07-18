package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class GiaTriTap {
    static int[] par, treeMax, treeMin, treeSize;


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
        treeMax[u] = Math.max(treeMax[u], treeMax[v]);
        treeMin[u] = Math.min(treeMin[u], treeMin[v]);
        treeSize[u] += treeSize[v];
    }

    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numVertices = inp.nextInt();
        int numQuery = inp.nextInt();

        par = new int[numVertices + 1];
        treeMax = new int[numVertices + 1];
        treeMin = new int[numVertices + 1];
        treeSize = new int[numVertices + 1];

        for (int i = 1; i <= numVertices; i++){
            par[i] = i;
            treeMax[i] = i;
            treeMin[i] = i;
            treeSize[i] = 1;
        }

        while (numQuery-- > 0) {
            String typeQuery = inp.next();
            if (typeQuery.equals("union")){
                 int u = inp.nextInt();
                 int v = inp.nextInt();

                 Union_Set(u, v);
            }
            else{
                int u = Find_Set(inp.nextInt());
                out.println(treeMin[u] + " " + treeMax[u] + " " + treeSize[u]);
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
