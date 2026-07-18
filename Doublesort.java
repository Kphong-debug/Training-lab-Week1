package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Doublesort {
    static int[] arrA, arrB;
    static int arrSize;
    static List<Swapping> swapList; 

    static int Count(){
        for (int i = 1; i <= arrSize; i++){
            int minPos = i, minValA = arrA[i], minValB = arrB[i];
            for (int j = i + 1; j <= arrSize; j++){
                if (arrA[j] <= minValA){
                    if (arrA[j] == minValA && minValB > arrB[j]){
                        minPos = j;
                        minValB = arrB[j];
                    }
                    else if (arrA[j] < minValA){
                        minPos = j;
                        minValA = arrA[j];
                        minValB = arrB[j];
                    }
                }
            }
            if (i > 1 && arrB[i - 1] > minValB) return -1;
            if (i == minPos) continue;
            int mid = arrA[i];
            arrA[i] = minValA;
            arrA[minPos] = mid;

            mid = arrB[i];
            arrB[i] = minValB;
            arrB[minPos] = mid;
            swapList.add(new Swapping(i, minPos));
        }
        return 1;
    }

    static class Swapping{
        int pos1, pos2;
        Swapping(int pos1, int pos2){
            this.pos1 = pos1;
            this.pos2 = pos2;
        }
    }
    public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numTest = inp.nextInt();
        while(numTest-- > 0){
            arrSize = inp.nextInt();
            arrA = new int[arrSize + 1];
            arrB = new int[arrSize + 1];
            swapList = new ArrayList<>();

            for (int i = 1; i <= arrSize; i++) arrA[i] = inp.nextInt();
            for (int i = 1; i <= arrSize; i++) arrB[i] = inp.nextInt();

            if (Count() == -1) out.println(-1);
            else{
                out.println(swapList.size());
                for (Swapping swap : swapList)
                    out.println(swap.pos1 + " " + swap.pos2);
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
