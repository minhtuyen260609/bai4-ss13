package com.example.bai4ss13.repository;

import com.example.bai4ss13.entity.Medicine;

import java.time.LocalDate;
import java.util.List;

public interface MedicineRepository {

    List<Medicine> findExpiredMedicines(LocalDate currentDate);

    default List<Medicine> findExpiredMedicines() {
        return findExpiredMedicines(LocalDate.now());
    }
}
