package mx.iteso.nlp.io;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DocumentLoader {

    public static List<String> loadDocuments(String folderPath) throws IOException {
        List<String> documents = new ArrayList<>();

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get(folderPath), "*.txt")) {
            for (Path entry : stream) {
                documents.add(new String(Files.readAllBytes(entry)));
            }
        }

        return documents;
    }
}