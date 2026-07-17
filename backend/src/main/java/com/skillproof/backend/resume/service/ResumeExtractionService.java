package com.skillproof.backend.resume.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ResumeExtractionService {

    private static final long MAX_FILE_SIZE_BYTES = 5 * 1024 * 1024; // 5 MB

    public String extractText(MultipartFile file) {
        validateFile(file);

        try (PDDocument document = Loader.loadPDF(file.getBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);

            if (text == null || text.isBlank()) {
                throw new ResumeParsingException(
                        "No readable text found in the PDF. It may be a scanned image rather than a text-based document."
                );
            }

            return text.trim();

        } catch (IOException e) {
            throw new ResumeParsingException("Failed to read the PDF file: " + e.getMessage());
        }
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ResumeParsingException("No file was uploaded.");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.equals("application/pdf")) {
            throw new ResumeParsingException("Only PDF files are supported.");
        }

        if (file.getSize() > MAX_FILE_SIZE_BYTES) {
            throw new ResumeParsingException("File is too large. Maximum size is 5MB.");
        }
    }
}