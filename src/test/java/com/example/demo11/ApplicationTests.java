package com.example.demo11;

import com.example.demo11.helper.Helper;
import com.example.demo11.service.ChatService;
import com.example.demo11.service.DataLoader;
import com.example.demo11.service.DataTransformer;
import org.junit.jupiter.api.Test;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.swing.text.Document;
import java.util.List;

@SpringBootTest
class ApplicationTests {


    @Autowired
    private DataLoader dataLoader;

    @Autowired
    private DataTransformer dataTransformer;

    @Autowired
    private VectorStore vectorStore;

    @Test
    void testDataLoader() {
        var documents = dataLoader.loadDocumentsFromJson();
        IO.println(documents.size());

        documents.forEach(item -> {
            IO.println(item);
        });


    }
    @Test
    void testPdfDataLoader() {
        List<Document> documents = this.dataLoader.loadDocumentsFromPdf();
        System.out.println(documents.size());
        documents.forEach(item -> {
            System.out.println(item);
            System.out.println("__________________-");
        });

        IO.println("Read__now going to transform");

        var transformedDocument = this.dataTransformer.transform(documents);
        System.out.println(transformedDocument.size());

//        going to save the data into database

        this.vectorStore.add(transformedDocument);
        System.out.println("Done");


    }

}