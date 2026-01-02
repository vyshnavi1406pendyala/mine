package com.mineops.dao;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.Transaction;

import org.hibernate.Session;

import com.example.util.HibernateUtil;
import com.mineops.entity.Equipment;
import com.mineops.entity.MineSite;
public class MineSiteDAO {
	// UC-CRUD-01: Register Mine Site
    public boolean registerMine(MineSite mine) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {
        Session s = HibernateUtil.getSessionFactory().openSession();

        if (s.get(MineSite.class, mine.getMineId()) != null) {
            s.close();
            return false; // mineId already exists
        }

        Transaction tx = (Transaction) s.beginTransaction();
        s.save(mine);
        tx.commit();
        s.close();
        return true;
    }

    // UC-CRUD-02: Update Mine Status
    public boolean updateMineStatus(int mineId, String status) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = (Transaction) s.beginTransaction();

        MineSite mine = s.get(MineSite.class, mineId);
        if (mine == null) {
            s.close();
            return false;
        }

        mine.setStatus(status);
        s.update(mine);
        tx.commit();
        s.close();
        return true;
    }

    // utility
    public boolean exists(int mineId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        boolean ok = s.get(MineSite.class, mineId) != null;
        s.close();
        return ok;
    }

	public void save(Equipment e) {
		// TODO Auto-generated method stub
		
	}
}
