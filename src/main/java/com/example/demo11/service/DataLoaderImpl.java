package com.example.demo11.service;

import com.google.api.client.util.Value;
import com.google.gson.stream.JsonReader;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import javax.swing.text.Document;
import java.util.List;

@Service
public class DataLoaderImpl implements DataLoader{

    @Value("classpath:sample_data.json")
    private Resource jsonResource;

    @Value("classpath:cricket_rules.pdf")
    private Resource pdfResource;

    @Override
    public List<Document> loadDocumentFromJson() {
        IO.println("started loading json");
        var jsonReader = new JsonReader(jsonResource, "project");
        return jsonReader.read();
    }
    @Override
    public List<Document> loadDocumentFromPfd() {
        var pdfReader = new PagePdfDocumentReader(pdfResource,
                PdfDocumentReaderConfig.builder()
                        .withPageTopMargin(0)
                        .withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
                                .withNumberOfTopTextLinesToDelete(0)
                                .build())
//                        .withPagesPerDocument(1)
                        .build()
        );
        return pdfReader.read();
    }
}
