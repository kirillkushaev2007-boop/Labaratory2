import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class Parsing {
    public List<SearchResult> parse(String json) throws JsonSyntaxException {
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        JsonArray searchArray = root.getAsJsonObject("query")
                                    .getAsJsonArray("search");
        Gson gson = new Gson();
        Type listType = new TypeToken<List<SearchResult>>() {}.getType();
        return gson.fromJson(searchArray, listType);
    }
}
