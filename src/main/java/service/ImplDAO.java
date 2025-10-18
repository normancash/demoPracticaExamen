package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import model.Sucursal;


import java.util.List;

public class ImplDAO implements IDAO {
    @Override
    public <T> List<T> getAll(String nameQuery, Class<T> clazz) {
        EntityManager entityManager = EntityManagerAdmin.getInstance();
        try {
            TypedQuery<T> query =  entityManager.createNamedQuery(nameQuery,clazz);
            return query.getResultList();
        }
        catch (Exception e) {e.printStackTrace();}
        finally{ entityManager.close();}
        return null;
    }

    @Override
    public <T> void insert(T entity) {
        EntityManager entityManager = EntityManagerAdmin.getInstance();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(entity);
            entityManager.getTransaction().commit();
        }
        catch (Exception e) {
            e.printStackTrace();
            entityManager.getTransaction().rollback();
        }
        finally{ entityManager.close();}
    }

    @Override
    public <T> void update(T entity) {

    }

    @Override
    public <T> void delete(T entity) {
        EntityManager entityManager = EntityManagerAdmin.getInstance();
        try {
            entityManager.getTransaction().begin();
            entityManager.remove(entityManager.merge(entity));
            entityManager.getTransaction().commit();
        }
        catch (Exception e) {
            e.printStackTrace();
            entityManager.getTransaction().rollback();
        }
        finally{ entityManager.close();}
    }

    @Override
    public <T> T findById(Integer id,Class<T> clazz) {
        EntityManager entityManager = EntityManagerAdmin.getInstance();
        try {
            T entity = entityManager.find(clazz, id);
            return entity;
        }
        catch (Exception e) {e.printStackTrace();}
        finally{ entityManager.close();}
        return null;
    }

   /* @Override
    public  List<Sucursal> getAll(String nameQuery) {
        EntityManager em = EntityManagerAdmin.getInstance();
        TypedQuery<Sucursal> query = em.createNamedQuery(nameQuery, Sucursal.class);
        return query.getResultList();
    }

    @Override
    public void insert(Sucursal entity) {
        EntityManager em = EntityManagerAdmin.getInstance();
        em.getTransaction().begin();
        em.persist(entity);
        em.flush();
        em.getTransaction().commit();
    }*/
}
