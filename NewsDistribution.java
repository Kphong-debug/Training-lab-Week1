package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class NewsDistribution {
    static int[] par, treeSize;

    static int Find_Group(int u){
        if (u == par[u]) return u;
        return par[u] = Find_Group(par[u]);
    }

    static void Make_Friend(int u, int v){
        u = Find_Group(u);
        v = Find_Group(v);

        if (u == v) return;
        if (treeSize[u] < treeSize[v]){
            int mid = u;
            u = v;
            v = mid;
        }

        par[v] = u;
        treeSize[u] += treeSize[v];
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numPerson = inp.nextInt();
        int numGroups = inp.nextInt();
        
        par = new int[numPerson + 1];
        treeSize = new int[numPerson + 1];

        for (int i = 1; i <= numPerson; i++){
            par[i] = i;
            treeSize[i] = 1;
        }
        
        for (int i = 1; i <= numGroups; i++){
            int sizeGroup = inp.nextInt();
            int pre = -1;
            while (sizeGroup-- > 0) {
                int person = inp.nextInt();
                if (pre != -1) Make_Friend(pre, person);
                pre = person;
            }
        }
        
        for (int i = 1; i <= numPerson; i++){
            int u = Find_Group(i);
            out.println(treeSize[u]);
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
