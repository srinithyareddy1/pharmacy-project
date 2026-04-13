package com.example.pharmacy.service;

import net.sourceforge.tess4j.*;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class PrescriptionService {

    public String extractText(File file) {
        try {
            // 🔥 IMPORTANT FIX
            System.setProperty("jna.library.path", "/opt/homebrew/opt/tesseract/lib");

            Tesseract tesseract = new Tesseract();

            tesseract.setDatapath("/opt/homebrew/Cellar/tesseract/5.5.2/share/tessdata");

            return tesseract.doOCR(file);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error";
        }
    }
}