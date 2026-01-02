package com.mineops.dao;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.Transaction;

import org.hibernate.SharedSessionContract;

import com.example.util.HibernateUtil;
import com.mineops.entity.Worker;
import com.mysql.cj.Session;
public class WorkerDAO {
	// UC-CRUD-05: Register Worker
    public boolean registerWorker(Worker w) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {
        Session s = (Session) HibernateUtil.getSessionFactory().openSession();
        Transaction tx = (Transaction) ((SharedSessionContract) s).beginTransaction();
        ((org.hibernate.Session) s).save(w);
        tx.commit();
        s.forceClose();
        return true;
    }

    public boolean exists(int workerId) {
        Session s = (Session) HibernateUtil.getSessionFactory().openSession();
        boolean ok = ((org.hibernate.Session) s).get(Worker.class, workerId) != null;
        s.forceClose();
        return ok;
    }
}
