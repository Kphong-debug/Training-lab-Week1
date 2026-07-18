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

public class Monkeys {
    static int[] par, fallingTime, leftHand, rightHand, giveUpHand, treeSize;
    static List<Query> queryList;
    
    static int Find_Set(int u){
        if (u == par[u]) return u;
        int root = Find_Set(par[u]);
        fallingTime[u] = Math.min(fallingTime[u], fallingTime[par[u]]);
        return par[u] = root;
    }

    static boolean Union_Set(int u, int v){
        u = Find_Set(u);
        v = Find_Set(v);

        if (u == v) return true;
        if ((treeSize[u] < treeSize[v] && u != 1) || v == 1){
            int mid = u;
            u = v;
            v = mid;
        }

        par[v] = u;
        treeSize[u] += treeSize[v];
        return false;
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numMonkey = inp.nextInt();
        int second = inp.nextInt();

        leftHand = new int[numMonkey + 1];
        rightHand = new int[numMonkey + 1];
        par = new int[numMonkey + 1];
        fallingTime = new int[numMonkey + 1];
        giveUpHand = new int[numMonkey + 1];
        queryList = new ArrayList<>();
        treeSize = new int[numMonkey + 1];

        for (int i = 1; i <= numMonkey; i++){
            leftHand[i] = inp.nextInt();
            rightHand[i] = inp.nextInt();
            giveUpHand[i] = 0;
            treeSize[i] = 1;
            fallingTime[i] = second;
            par[i] = i;
        }

        for (int i = 1; i <= second; i++){
            int monkey = inp.nextInt();
            int hand = inp.nextInt();
            giveUpHand[monkey] += hand;
            queryList.add(new Query(monkey, hand));
        }

        
        for (int i = 1; i <= numMonkey; i++){
            if (giveUpHand[i] == 3) continue;
            if (giveUpHand[i] != 2 && rightHand[i] != -1) {
                Union_Set(i, rightHand[i]);
            }
            if (giveUpHand[i] != 1 && leftHand[i] != -1) {
                Union_Set(i, leftHand[i]);
            }
        }


        Collections.reverse(queryList);
        int time = second - 1;
        for (Query query : queryList){
            int monkeyTail;
            if (query.hand == 1) monkeyTail = leftHand[query.monkey];
            else monkeyTail = rightHand[query.monkey];
            
            int rootMonkey = Find_Set(query.monkey);
            int rootHoldingMonkey = Find_Set(monkeyTail);

            if (rootHoldingMonkey != rootMonkey){
                if (rootHoldingMonkey == 1) fallingTime[rootMonkey] = time;
                else fallingTime[rootHoldingMonkey] = time;
                Union_Set(rootHoldingMonkey, rootMonkey);
            }
            time--;
        }

        for (int i = 1; i <= numMonkey; i++){
            Find_Set(i);
            if (fallingTime[i] == second) out.println(-1);
            else out.println(fallingTime[i]);
        }
        out.flush();
    }
    static class Query{
        int monkey, hand;
        Query(int monkey, int hand){
            this.monkey = monkey;
            this.hand = hand;
        }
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
