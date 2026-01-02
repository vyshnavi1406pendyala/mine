package com.mineops.dao;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.util.HibernateUtil;
import com.mineops.entity.ShiftLog;
public class ShiftLogDAO {
	// UC-CRUD-06: Create Shift Log
    public boolean createShift(ShiftLog shift) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        if (s.get(ShiftLog.class, shift.getShiftId()) != null) {
            s.close();
            return false; // duplicate shiftId
        }

        Transaction tx = s.beginTransaction();
        s.save(shift);
        tx.commit();
        s.close();
        return true;
    }
}
