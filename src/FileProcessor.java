import java.util.stream.Collectors;

public class FileProcessor {
    public String filterText(String content, String searchString){
        return content.lines()
                .filter(line -> line.contains(searchString))
                .collect(Collectors.joining("\n"));
    }
}
