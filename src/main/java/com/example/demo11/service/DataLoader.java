package com.example.demo11.service;

import javax.swing.text.Document;
import java.util.List;

public interface DataLoader {

    List<Document> loadDocumentFromJson();

    List<Document> loadDocumentFromPfd();
}
