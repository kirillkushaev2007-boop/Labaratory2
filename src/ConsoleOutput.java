import java.util.List;

public class ConsoleOutput {
    public static int printResults(List<SearchResult> results){
        System.out.println("ВЫБЕРИТЕ НОМЕР СТАТЬИ.");
        int cnt=1;
        for (SearchResult result : results){
            System.out.println(cnt + "." + result.getTitle());
            cnt++;
        }
        return cnt;
    }
}
