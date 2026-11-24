import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class OpenerBrowser {
    public static void openBrowser(String pageid){
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)){
                String  beginURL="https://ru.wikipedia.org/w/index.php?curid=";
                String endedURL=beginURL+pageid;
                Desktop.getDesktop().browse(new URI(endedURL));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (URISyntaxException e){
            throw new RuntimeException(e);
        }
    }
}
