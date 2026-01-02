package com.mineops.dao;
import org.hibernate.SharedSessionContract;
import org.hibernate.Transaction;

import com.example.util.HibernateUtil;
import com.mineops.entity.EquipmentUsage;
import com.mysql.cj.Session;
public class EquipmentUsageDAO {
	// UC-CRUD-08: Record Equipment Usage
    public boolean recordUsage(EquipmentUsage u) {
        Session s = (Session) HibernateUtil.getSessionFactory().openSession();
        Transaction tx = ((SharedSessionContract) s).beginTransaction();
        ((org.hibernate.Session) s).save(u);
        tx.commit();
        s.forceClose();
        return true;
    }
}
