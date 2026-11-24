```mermaid
classDiagram
    class Main {
        +main(String[] args)\$
    }

    class ClientInput {
        -Scanner scanner
        +String readQuery()
        +int readNumber(int maxCount)
        %% Читает выбранный пользователем номер статьи Wiki
    }

    class MessageAPI {
        +String search(String query)
    }

    class Parsing {
        +List~SearchResult~ parse(String json)
    }

    class SearchResult {
        -String title
        -String pageId
        -String snippet
        +String toString
    }

    class ConsoleOutput {
        +void printResults(List~SearchResult~ results)
    }

    class OpenerBrowser {
        +boolean openBrowser(String pageId)
    }

    Main --> ClientInput
    Main --> MessageAPI
    Main --> Parsing
    Main --> ConsoleOutput
    Main --> OpenerBrowser
    Parsing ..> SearchResult
    ConsoleOutput ..> SearchResult
```
