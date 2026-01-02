package com.mineops.dao;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.util.HibernateUtil;
import com.mineops.entity.Equipment;

public class EquipmentDAO {
	 // UC-CRUD-03: Register Equipment
    public boolean registerEquipment(Equipment e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(e);
        tx.commit();
        s.close();
        return true;
    }

    // UC-CRUD-04: Transfer Equipment Between Mines
    public boolean transferEquipment(int equipmentId, int newMineId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        Equipment e = s.get(Equipment.class, equipmentId);
        if (e == null) {
            s.close();
            return false;
        }

        e.setMineId(newMineId);
        s.update(e);
        tx.commit();
        s.close();
        return true;
    }

    public Equipment findById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Equipment e = s.get(Equipment.class, id);
        s.close();
        return e;
    }
}
