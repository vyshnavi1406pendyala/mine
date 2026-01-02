package com.mineops.dao;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.Transaction;

import org.hibernate.SharedSessionContract;

import com.example.util.HibernateUtil;
import com.mineops.entity.ProductionLog;
import com.mysql.cj.Session;
public class ProductionLogDAO {
	// UC-CRUD-07: Record Daily Production
    public boolean recordProduction(ProductionLog p) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {

        if (p.getTonnes() <= 0 || p.getGrade() < 0 || p.getGrade() > 100)
            return false;

        Session s = (Session) HibernateUtil.getSessionFactory().openSession();
        Transaction tx = (Transaction) ((SharedSessionContract) s).beginTransaction();
        ((org.hibernate.Session) s).save(p);
        tx.commit();
        s.forceClose();
        return true;
    }
}
