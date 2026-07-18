package Week1;

public class NumberofProvince {
    static int[] par, treeSize;

    static int Find_Set(int u){
        if (u == par[u]) return u;
        return par[u] = Find_Set(par[u]);
    }

    static boolean Union_Set(int u, int v){
        u = Find_Set(u);
        v = Find_Set(v);

        if (u == v) return false;
        if (treeSize[u] < treeSize[v]){
            int mid = u;
            u = v;
            v = mid;
        }

        par[v] = u;
        return true;
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = n;

        for (int i = 0; i < n; i++)
            par[i] = i;

        for (int i = 0; i < n; i++){
            for (int j = i + 1; j < n; j++){
                if (isConnected[i][j] == 1){
                    if (Union_Set(i, j) == false) count--;
                }
            }
        }
        return count;
    }
}
