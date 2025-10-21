
package services;

import dao.Idao;
import entities.Machine;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class MachineService implements Idao <Machine >{

    @Override
    public Boolean create(Machine o) {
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
    public Boolean delete(Machine o) {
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
    public Boolean update(Machine o) {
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
    public Machine findById(int id) {
         Session s=null;
       Transaction tx=null;
       Machine machine=null;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       machine =(Machine) s.get(Machine.class, id);
       tx.commit();
      
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
     
       }
       finally{
       if(s!=null) s.close();
       }
       
       return machine;
    
    }

    @Override
    public List<Machine> findAll() {
            Session s=null;
       Transaction tx=null;
       List<Machine> machine=null;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       machine =s.createQuery("from Machine").list();
       tx.commit();
      
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
     
       }
       finally{
       if(s!=null) s.close();
       }
       
       return machine;
    }
    
      public List<Machine> findByDate(Date d1,Date d2){
      
         Session s=null;
       Transaction tx=null;
       List<Machine> machine=null;
       try{
       s=HibernateUtil.getSessionFactory().openSession();
       tx=s.beginTransaction();
       machine =s.getNamedQuery("findByDate").setParameter("d1", d1).setParameter("d2",d2).list();
       tx.commit();
      
       }catch (HibernateException e){
       if(tx!=null) tx.rollback();
     
       }
       finally{
       if(s!=null) s.close();
       }
       
       return machine;
      
      } 
    
}
