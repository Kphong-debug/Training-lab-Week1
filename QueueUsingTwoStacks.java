package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

public class QueueUsingTwoStacks {

    static List<Query> queryList;
    static Deque<Integer> stack, revereStack;

    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numQuery = inp.nextInt();
        stack = new ArrayDeque<>();
        revereStack = new ArrayDeque<>();
        queryList = new ArrayList<>();

        while(numQuery-- > 0){
            int typeQuery = inp.nextInt();
            int addNum = -1;
            if (typeQuery == 1) addNum = inp.nextInt();
            queryList.add(new Query(typeQuery, addNum));
        }

        for (Query query: queryList){
            if (query.typeQuery != 1) continue;
            stack.push(query.addNum);
        }
        while (!stack.isEmpty()) { 
            revereStack.push(stack.peek());
            //out.print(stack.peek() + " ");
            stack.pop();
        }
        //out.println();

        for (Query query : queryList){
            if (query.typeQuery == 2)
                revereStack.pop();
            else if (query.typeQuery == 3){
                out.println(revereStack.peek());
            }
        }
        out.flush();
    }

    static class Query{
        int typeQuery, addNum;
        Query(int typeQuery, int addNum){
            this.typeQuery = typeQuery;
            this.addNum = addNum;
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
