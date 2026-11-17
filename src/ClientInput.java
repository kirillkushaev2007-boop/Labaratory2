import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
public class ClientInput {
    private final  Scanner scanner = new Scanner(System.in);

    public String readQuery() {
        System.out.print("Введите запрос: ");
        String clientInput=scanner.nextLine().trim();
        if (clientInput.isEmpty()){
            return null;
        }
        return URLEncoder.encode(clientInput, StandardCharsets.UTF_8);
    }
}