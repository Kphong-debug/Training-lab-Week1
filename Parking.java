package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Parking {
    static int[] freeParkSpace;
    static int numCar;

    static int Find_Free_Space(int u){
        if (u == freeParkSpace[u] || u - numCar == freeParkSpace[u]) return freeParkSpace[u];
        return freeParkSpace[u] = Find_Free_Space(freeParkSpace[u]);
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        numCar = inp.nextInt();
        freeParkSpace = new int[numCar * 2 + 1];
        for (int i = 1; i <= numCar; i++)
            freeParkSpace[i] = freeParkSpace[i + numCar] = i;

        for (int i = 1; i <= numCar; i++){
            int u = Find_Free_Space(inp.nextInt());
            out.print(u + " ");
            freeParkSpace[u] = freeParkSpace[u + 1];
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