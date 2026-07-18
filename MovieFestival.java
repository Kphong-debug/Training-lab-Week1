package Week1;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class MovieFestival {
    static List<Movie> movieList;

     public static void main(String[] args) {
        FastReader inp = new FastReader();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int numMovies = inp.nextInt();
        movieList = new ArrayList<>();

        for (int i = 1; i <= numMovies; i++){
            movieList.add(new Movie(inp.nextInt(), inp.nextInt()));
        }

        movieList.sort((a, b) -> {
            if (a.endTime != b.endTime)
                return Integer.compare(a.endTime, b.endTime);
            return Integer.compare(a.startTime, b.startTime);
        });

        int lastEndTime = 0, ans = 0;
        for (Movie movie : movieList){
            if (movie.startTime >= lastEndTime){
                ans++;
                lastEndTime = movie.endTime;
            }
        }
        out.println(ans);
        out.flush();
    }

    static class Movie{
        int startTime, endTime;
        Movie(int startTime, int endTime){
            this.startTime = startTime;
            this.endTime = endTime;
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
