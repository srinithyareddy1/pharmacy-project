package com.example.pharmacy;

import net.sourceforge.tess4j.*;
import java.io.File;

public class TestOCR {
    public static void main(String[] args) {
        try {
            System.setProperty("jna.library.path", "/opt/homebrew/opt/tesseract/lib");
            Tesseract tesseract = new Tesseract();
            tesseract.setDatapath("/opt/homebrew/Cellar/tesseract/5.5.2/share/tessdata");

            File file = new File("uploads/tab.jpeg");
            String result = tesseract.doOCR(file);
            System.out.println("--- OCR OUTPUT ---");
            System.out.println(result);
            System.out.println("------------------");
            System.out.println("HEX DUMP OF OUTPUT");
            for (char c : result.toCharArray()) {
                System.out.printf("%04x ", (int) c);
            }
            System.out.println();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
