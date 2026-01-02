package com.mineops.dao;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.util.HibernateUtil;
import com.mineops.entity.SafetyIncident;
public class SafetyIncidentDAO {
	// UC-CRUD-09: Report Safety Incident
    public boolean reportIncident(SafetyIncident si) {

        if (si.getSeverity() < 1 || si.getSeverity() > 5)
            return false;

        si.setStatus("OPEN");

        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(si);
        tx.commit();
        s.close();
        return true;
    }

    // UC-CRUD-10: Close Safety Incident
    public boolean closeIncident(int incidentId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        SafetyIncident si = s.get(SafetyIncident.class, incidentId);
        if (si == null || "CLOSED".equals(si.getStatus())) {
            s.close();
            return false;
        }

        si.setStatus("CLOSED");
        s.update(si);
        tx.commit();
        s.close();
        return true;
    }
}
