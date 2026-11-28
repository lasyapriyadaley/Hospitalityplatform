package com.ps016.booking.repo;

import com.ps016.booking.model.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.*;
import java.util.*;

@Repository
public class HospitalityRepository {

    private final EntityManager em;

    public HospitalityRepository(EntityManager em) {
        this.em = em;
    }

    public long countStaff() {
        return ((Number) em.createQuery("select count(s) from Staff s").getSingleResult()).longValue();
    }

    public long countFnb() {
        return ((Number) em.createQuery("select count(f) from FnbItem f").getSingleResult()).longValue();
    }

    @Transactional
    public void saveStaff(Staff s) {
        em.persist(s);
    }

    @Transactional
    public void saveFnb(FnbItem f) {
        em.persist(f);
    }

    public List<Staff> staff() {
        return em.createQuery(
                "select s from Staff s order by s.department",
                Staff.class
        ).getResultList();
    }

    public List<FnbItem> fnb() {
        return em.createQuery(
                "select f from FnbItem f order by f.category",
                FnbItem.class
        ).getResultList();
    }

    public List<HousekeepingTask> housekeeping() {
        return em.createQuery(
                "select h from HousekeepingTask h order by h.updatedAt desc",
                HousekeepingTask.class
        ).getResultList();
    }

    @Transactional
    public HousekeepingTask saveHousekeeping(HousekeepingTask h) {
        if (h.getUpdatedAt() == null) {
        }

        em.persist(h);
        return h;
    }
}