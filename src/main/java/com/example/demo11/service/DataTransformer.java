package com.example.demo11.service;

import javax.swing.text.Document;
import java.util.List;

public interface DataTransformer {

    List<Document> transform(List<Document> documents);
}
