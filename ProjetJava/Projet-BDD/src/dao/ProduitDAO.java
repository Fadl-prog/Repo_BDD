package dao; 

import entity.Produit;
import entity.HibernateUtil; 
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ProduitDAO {

    public void save(Produit produit) {
        Transaction transaction = null;
        Session session = null; 

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            
            session.save(produit); 
            
            transaction.commit();
            System.out.println("Produit ajouté avec succès !");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); 
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    public Produit getById(Integer id) {
        Transaction transaction = null;
        Session session = null;
        Produit produit = null;
        
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            
            produit = (Produit)session.get(Produit.class, id);
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return produit;
    }

    public List<Produit> getAll() {
        Transaction transaction = null;
        Session session = null;
        List<Produit> produits = null;
        
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            
            produits = (List<Produit>) session.createQuery("from Produit").list();
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return produits;
    }
    public void update(Produit produit) {
        Transaction transaction = null;
        Session session = null;
        
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            
            session.update(produit); 
            
            transaction.commit();
            System.out.println("Produit mis à jour avec succès !");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    public void delete(Integer id) {
        Transaction transaction = null;
        Session session = null;
        
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            
            Produit produit =(Produit) session.get(Produit.class, id);
            if (produit != null) {
                session.delete(produit);
                System.out.println("Produit supprimé avec succès !");
            } else {
                System.out.println("Le produit avec l'ID " + id + " n'existe pas.");
            }
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}