mermaid ```
classDiagram
  class ClientInput{
    -Scanner scanner
    +String readQuery()
  }
  class MessageAPI{
    +String search(String query)
  }
  class Parsing{
    +List~SearchResult~ parse(String json)
  }
  class SearchResult{
    -String title
    -int pageId
    -String snippet
  }
  class OpenerBrowser{
    +boolean openBrowser(String pageId)
  }
  class Main{
    +main(String[] args)
  }

  Main --> ClientInput
  Main --> MessageAPI
  Main --> Parsing 
  Main --> OpenerBrowser
  Parsing --> SearchResult
``
