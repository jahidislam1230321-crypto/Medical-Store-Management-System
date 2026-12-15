
package service;

import java.util.ArrayList;
import model.Medicine;

public class MedicineService {

    private ArrayList<Medicine> medicines = new ArrayList<>();

    public boolean addMedicine(Medicine medicine) {
        if (searchMedicine(medicine.getMedicineId()) != null) {
            return false;
        }

        medicines.add(medicine);
        return true;
    }

    public ArrayList<Medicine> getAllMedicines() {
        return medicines;
    }

    public Medicine searchMedicine(String id) {
        for (Medicine m : medicines) {
            if (m.getMedicineId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    public boolean updateMedicine(String id, String name,
            String company, double price,
            int quantity, String expiryDate) {

        Medicine m = searchMedicine(id);

        if (m != null) {
            m.setName(name);
            m.setCompany(company);
            m.setPrice(price);
            m.setQuantity(quantity);
            m.setExpiryDate(expiryDate);
            return true;
        }

        return false;
    }

    public boolean deleteMedicine(String id) {
        Medicine m = searchMedicine(id);

        if (m != null) {
            medicines.remove(m);
            return true;
        }

        return false;
    }
}
