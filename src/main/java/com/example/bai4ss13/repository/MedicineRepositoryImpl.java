package com.example.bai4ss13.repository;

import com.example.bai4ss13.entity.Medicine;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional(readOnly = true)
public class MedicineRepositoryImpl implements MedicineRepository {

    private final EntityManager entityManager;

    public MedicineRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        Session session = entityManager.unwrap(Session.class);

        return session.createQuery(
                        "from Medicine m where m.expiryDate < :currentDate order by m.expiryDate asc",
                        Medicine.class
                )
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}
