public class SearchResult {
    private String title;
    private String pageid;
    private String snippet;


    public SearchResult(){
        title=null;
        pageid =null;
        snippet=null;
    }
    public SearchResult(String title, String pageId, String snippet){
        this.title=title;
        this.pageid =pageId;
        this.snippet=snippet;
    }
    public String getPageid() {
        return pageid;
    }

    public String getTitle() {
        return title;
    }

    public String getSnippet() {
        return snippet;
    }
    @Override
    public String toString() {
        return "\nЗаголовок: " + title + " (ID: " + pageid + ")\nОписание: " + snippet + "\n";
    }
}
