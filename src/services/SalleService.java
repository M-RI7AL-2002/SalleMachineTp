
package services;

import dao.Idao;
import entities.Salle;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class SalleService implements Idao <Salle >{

    @Override
    public Boolean create(Salle o) {
       Session s=null;
       Transaction tx=null;
       Boolean status=false;
       try{
                s=HibernateUtil.getSessionFactory().openSession();
                   tx=s.beginTransaction();
               s.save(o);
                 tx.commit();
       status=true;
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
       status=false;
       }
       finally{
       if(s!=null) s.close();
       }
       
       return status;
    }

    @Override
    public Boolean delete(Salle o) {
         Session s=null;
       Transaction tx=null;
       Boolean status=false;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       s.delete(o);
       tx.commit();
       status=true;
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
       status=false;
       }
       finally{
       if(s!=null) s.close();
       }
       
       return status;
    
    }

    @Override
    public Boolean update(Salle o) {
        Session s=null;
       Transaction tx=null;
       Boolean status=false;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       s.update(o);
       tx.commit();
       status=true;
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
       status=false;
       }
       finally{
       if(s!=null) s.close();
       }
       
       return status;
    
    }

    @Override
    public Salle findById(int id) {
         Session s=null;
       Transaction tx=null;
       Salle salle=null;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       salle =(Salle) s.get(Salle.class, id);
       tx.commit();
      
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
     
       }
       finally{
       if(s!=null) s.close();
       }
       
       return salle;
    
    }

    @Override
    public List<Salle> findAll() {
            Session s=null;
       Transaction tx=null;
       List<Salle> salle=null;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       salle =s.createQuery("from Salle").list();
       tx.commit();
      
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
     
       }
       finally{
       if(s!=null) s.close();
       }
       
       return salle;
    }
    
}
