import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.InputMismatchException;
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

    public int readNumber(){
        int clientInput=-1;
        try{
            clientInput=scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e){
            scanner.nextLine();
            System.out.println("Нужно ввести число");
        }
        if (clientInput<=0){System.out.println("Нужно ввести натуральное число.");
        return -1;}
        else return clientInput;

    }
}