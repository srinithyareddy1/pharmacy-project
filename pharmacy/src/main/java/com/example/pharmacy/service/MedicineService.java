package com.example.pharmacy.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.text.similarity.LevenshteinDistance;
import org.springframework.stereotype.Service;

import com.example.pharmacy.entity.Medicine;
import com.example.pharmacy.repository.MedicineRepository;
import org.apache.commons.text.similarity.LevenshteinDistance;


@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository){
        this.medicineRepository=medicineRepository;
    }

    //add medicine
    public Medicine addMedicine(Medicine medicine){
        return medicineRepository.save(medicine);
    }
    //get all medicines
    public List<Medicine> getAllMedicines(){
        return medicineRepository.findAll();
    }
    //get medicine by id
    public Medicine getMedicineById(Long id){
        return medicineRepository.findById(id).orElse(null);
    }
    //delete medicine
    public void deleteMedicine(Long id){
        medicineRepository.deleteById(id);
    }
    //update stock 
    public Medicine updateStock(Long id, int quantity){
        Medicine medicine = medicineRepository.findById(id).orElse(null);

        if (medicine !=null){
            medicine.setStock(quantity);
            return medicineRepository.save(medicine);
        }
        return null;
    }
    public List<Medicine> getByCategory(String category){
        return medicineRepository.findByCategory(category);
    }
    public List<Medicine> searchMedicine(String name){
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }
    public List<Medicine> fuzzySearch(String input) {

        List<Medicine> allMedicines = medicineRepository.findAll();
        List<Medicine> result = new ArrayList<>();

        if (input == null || input.trim().isEmpty()) {
            return result;
        }

        LevenshteinDistance distance = new LevenshteinDistance();
        String lowerInput = input.toLowerCase();

        // 1. Direct substring match (highly accurate if OCR works well)
        for (Medicine med : allMedicines) {
            if (lowerInput.contains(med.getName().toLowerCase())) {
                if (!result.contains(med)) {
                    result.add(med);
                }
            }
        }

        // If we found exact matches, return them immediately
        if (!result.isEmpty()) {
            return result;
        }

        // 2. Proportional Fuzzy Match (Handles severe OCR destruction of handwriting)
        // e.g. OCR reads "paracetmol-650" as "conacetrol- 650"
        String normalizedInput = lowerInput.replaceAll("[^a-zA-Z0-9]", "");

        for (Medicine med : allMedicines) {
            String medName = med.getName().toLowerCase();
            String normalizedMedName = medName.replaceAll("[^a-zA-Z0-9]", "");

            // If the normalized medicine name is directly inside the normalized OCR text
            if (normalizedInput.contains(normalizedMedName)) {
                if (!result.contains(med)) result.add(med);
                continue;
            }

            // Calculate Levenshtein distance on the entire merged string
            // We use the normalized strings to ignore arbitrary spaces added by OCR
            int dist = distance.apply(normalizedInput, normalizedMedName);
            int maxLength = Math.max(normalizedInput.length(), normalizedMedName.length());

            // Allow up to 50% of the characters to be completely wrong (OCR handwriting is terrible)
            // For "conacetrol650" (13) vs "paracetamol650" (14), dist is ~6. 
            // 6 <= (14 / 2) -> 6 <= 7 -> MATCH!
            if (dist <= (maxLength / 2)) {
                if (!result.contains(med)) {
                    result.add(med);
                }
            } else {
                // As a fallback, check if any large chunk of the medicine name is very similar to a chunk in the input
                // Split the OCR text into raw words and do partial checks
                String[] inputWords = lowerInput.split("[^a-zA-Z0-9]+");
                String[] medWords = medName.split("[^a-zA-Z0-9]+");
                
                boolean matchFound = false;
                for (String mWord : medWords) {
                    if (mWord.length() < 4) continue; // Only check significant words like "paracetamol"
                    
                    for (String iWord : inputWords) {
                        if (iWord.length() < 4) continue;
                        
                        int wordDist = distance.apply(mWord, iWord);
                        int maxWordLen = Math.max(mWord.length(), iWord.length());
                        
                        // If an individual significant word is 40% similar, consider it a match
                        if (wordDist <= (maxWordLen / 2.5)) {
                            matchFound = true;
                            break;
                        }
                    }
                    if (matchFound) break;
                }
                
                if (matchFound && !result.contains(med)) {
                    result.add(med);
                }
            }
        }

        return result;
    }
}
