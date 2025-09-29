package com.pharmapulse.service;

import dao.MedicineDAO;
import model.Medicine;

import java.util.List;

public class MedicineService {
    private MedicineDAO dao = new MedicineDAO();

    public boolean addMedicine(Medicine med) {
        // Validate expiry date, quantity etc.
        return dao.addMedicine(med);
    }

    public boolean updateMedicine(Medicine med) {
        return dao.updateMedicine(med);
    }

    public boolean deleteMedicine(int medId) {
        return dao.deleteMedicine(medId);
    }

    public Medicine getMedicineById(int id) {
        return dao.getMedicineById(id);
    }

    public Medicine getMedicineByBarcode(String barcode) {
        return dao.getMedicineByBarcode(barcode);
    }

    public List<Medicine> getAllMedicines() {
        return dao.getAllMedicines();
    }

    public List<Medicine> getLowStock(int threshold) {
        return dao.getLowStock(threshold);
    }

    public List<Medicine> getExpiredMedicines() {
        return dao.getExpiredMedicines();
    }
}
