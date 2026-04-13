package com.example.pharmacy.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.pharmacy.entity.Medicine;
import com.example.pharmacy.service.MedicineService;
import com.example.pharmacy.service.PrescriptionService;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService){
        this.medicineService=medicineService;
    }
    @Autowired
private PrescriptionService prescriptionService;

    //add medicine
    @PostMapping
    public Medicine addMedicine(@RequestBody Medicine medicine){
        return medicineService.addMedicine(medicine);
    }
    //get all medicines
    @GetMapping
    public List<Medicine> getAllMedicines(){
        return medicineService.getAllMedicines();
        
    }
    //get medicine by id
    @GetMapping("/{id}")
    public Medicine getMedicineById(@PathVariable Long id){
        return medicineService.getMedicineById(null);
    }
    //Delete medicine
    @DeleteMapping("{id}")
    public void deleteMedicine(@PathVariable Long id){
         medicineService.deleteMedicine(id);
    }
    //update stock
    @PutMapping("/{id}/stock")
    public Medicine updateStock(@PathVariable Long id,@RequestParam int quantity){
        return medicineService.updateStock(id, quantity);
    }
    //filter by category
    @GetMapping("/category/{category}")
    public List<Medicine> getByCategory(@PathVariable String category){
        return medicineService.getByCategory(category);
    }
    //search
    @GetMapping("/search")
    public List<Medicine> search(@RequestParam String name){
        return medicineService.searchMedicine(name);
    }
    @GetMapping("/fuzzy-search")
public List<Medicine> fuzzySearch(@RequestParam String name) {
    return medicineService.fuzzySearch(name);
}
@PostMapping("/prescription-search")
public Object prescriptionSearch(@RequestParam("file") MultipartFile file) {

    try {
        // 📁 Absolute upload directory
        String uploadDir = System.getProperty("user.dir") + "/uploads/";

        // 📁 Create folder if not exists
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 📄 File path
        String filePath = uploadDir + file.getOriginalFilename();

        // 💾 Save file
        file.transferTo(new File(filePath));

        System.out.println("File saved at: " + filePath);

        // 🔍 Extract text using OCR
        String extractedText = prescriptionService.extractText(new File(filePath));
        System.out.println("Extracted Text: " + extractedText);
        

        // 💊 Search medicines using extracted text
        List<Medicine> medicines = medicineService.fuzzySearch(extractedText);

        // ❌ No medicines found
        if (medicines.isEmpty()) {
            return "No medicines found";
        }

        // ✅ Return medicines
        return medicines;

    } catch (Exception e) {
        e.printStackTrace();
        return "Error processing prescription";
    }
}
}
