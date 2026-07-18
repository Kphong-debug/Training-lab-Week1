package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class CuttingAGraph {
    static int[] par, treeSize;
    static List<Query> queryList;
    static List<String> ans;

    static int Find_Set(int u){
        if (u == par[u]) return u;
        return par[u] = Find_Set(par[u]);
    }
    static void Union_Set(int u, int v){
        u = Find_Set(u);
        v = Find_Set(v);

        if (u == v) return ;
        if (treeSize[u] < treeSize[v]){
            int mid = u;
            u = v;
            v = mid;
        }

        par[v] = u;
    }

    static boolean check(int u, int v){
        u = Find_Set(u);
        v = Find_Set(v);

        return (u == v);
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        int numVertices = inp.nextInt(), numEdges = inp.nextInt(), numQuery = inp.nextInt();
        par = new int[numVertices + 1];
        treeSize = new int[numVertices + 1];
        queryList = new ArrayList<>();
        ans = new ArrayList<>();

        for (int i = 1; i <= numVertices; i++) {
            par[i] = i;
            treeSize[i] = 1;
        }
        for (int i = 1; i <= numEdges; i++){
            int u = inp.nextInt(), v = inp.nextInt();
        }

        while(numQuery-- > 0){
            String typeQuery = inp.next();
            int u = inp.nextInt();
            int v = inp.nextInt();
            queryList.add(new Query(typeQuery, u, v));
        }

        Collections.reverse(queryList); // Hàm đảo chiều danh sách
        for (Query query : queryList){
            if (query.typeQuery.equals("cut"))
                Union_Set(query.u, query.v);
            else{
                if (check(query.u, query.v))
                    ans.add("YES");
                else ans.add("NO");
            }
        }

        Collections.reverse(ans);
        for (String x : ans) out.println(x);
        out.flush();
    }

    static class Query{
        String typeQuery;
        int u, v;
        Query(String typeQuery, int u, int v){
            this.typeQuery = typeQuery;
            this.u = u;
            this.v = v;
        }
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
