import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class MessageAPI {
    private final String BASE_URL =
            "https://ru.wikipedia.org/w/api.php"
                    + "?action=query"
                    + "&list=search"
                    + "&utf8="
                    + "&format=json"
                    + "&srsearch=";
    public String search(String query){
        if (query==null || query.isEmpty()){
            throw new IllegalArgumentException("Запрос пустой, попробуйте заново");
        }
        String url= BASE_URL +query;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Labaratory2App/1.0 (student@example.com)")
                .GET()
                .build();

        try{
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch(IOException | InterruptedException e) {
            System.out.println("Не удалось подключиться к Википедии: " + e.getMessage());
            return null;
        }
    }
}