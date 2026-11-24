import java.util.List;

public class Main {
    public static void main(String [] args){
        ClientInput client = new ClientInput();
        String message=client.readQuery();
        MessageAPI messageAPI = new MessageAPI();
        String answerAPI=messageAPI.search(message);
        Parsing parsing = new Parsing();
        List<SearchResult> results =parsing.parse(answerAPI);
        while(true) {
            if (!results.isEmpty()) {
                int outputDigit=ConsoleOutput.printResults(results);
                int readDigit=client.readNumber();
                if (outputDigit<=readDigit || readDigit<=0)
                {
                    System.out.println("Нет статьи с таким номером");
                    continue;
                }
                else {
                    OpenerBrowser.openBrowser(results.get(readDigit-1).getPageid());
                    return;
                }
            }
            else {
                System.out.println("Ничего не нашлось(");
                return;
            }
        }

    }
}
