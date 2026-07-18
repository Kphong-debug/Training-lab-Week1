package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class ColorQuery {
    static int[] par;
    static int[] arr;
    static int[] treeSize;
    static Map<Integer, Integer>[]  tree;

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
        
        for (Map.Entry<Integer, Integer> x : tree[v].entrySet()){
            int color = x.getKey();
            int colorQuantity = x.getValue();
            tree[u].put(color, tree[u].getOrDefault(color, 0) + colorQuantity);
        }

        tree[v] = null;

    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int arrSize = inp.nextInt();
        int numQuery = inp.nextInt();
        arr = new int[arrSize + 1];
        par = new int[arrSize + 1];
        treeSize = new int[arrSize + 1];
        tree = new HashMap[arrSize + 1];

        for (int i = 1; i <= arrSize; i++){
            arr[i] = inp.nextInt();
            par[i] = i;
            treeSize[i] = 1;
            tree[i] = new HashMap<>();
            tree[i].put(arr[i], 1);
        }

        for (int i = 1; i <= numQuery; i++){
            int typeQueery = inp.nextInt();
            int u = inp.nextInt();
            int v = inp.nextInt();

            if (typeQueery == 1) Union_Set(u, v);
            else{
                u = Find_Set(u);
                out.println(tree[u].getOrDefault(v, 0));

            }
        }
        out.flush();
    }
    static class FastReader { // Luồng đọc nhanh tương tự ios_base trong C++
        BufferedReader reader; // Đọc có bộ nhớ Buffer -> Đọc nhanh hơn
        StringTokenizer str; // Chia chuỗi xâu thành các từ

        public FastReader(){    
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
            return str.nextToken(); // nextToken giúp cắt và trả về từ tiếp theo
        }

        int nextInt(){
            return Integer.parseInt(next());
        }
    }
}
