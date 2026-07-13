package br.com.rpires.dao.generic;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;

import anotacao.TipoChave;
import br.com.rpires.dao.Persistente;
import br.com.rpires.dao.generic.jpa.JpaUtil;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.MaisDeUmRegistroException;
import br.com.rpires.exceptions.TableException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;
import jakarta.persistence.TypedQuery;

/**
 * Classe generica que implementa interface generica com os metodos de CRUD.
 */
public abstract class GenericDAO<T extends Persistente, E extends Serializable> implements IGenericDAO<T, E> {

    public abstract Class<T> getTipoClasse();

    public abstract void atualiarDados(T entity, T entityCadastrado);

    public E getChave(T entity) throws TipoChaveNaoEncontradaException {
        Field field = getCampoChave(entity.getClass());
        TipoChave tipoChave = field.getAnnotation(TipoChave.class);
        String nomeMetodo = tipoChave.value();

        try {
            Method method = entity.getClass().getMethod(nomeMetodo);
            return (E) method.invoke(entity);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            throw new TipoChaveNaoEncontradaException("Chave principal do objeto " + entity.getClass() + " nao encontrada", e);
        }
    }

    @Override
    public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
        EntityManager entityManager = getEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(entity);
            entityManager.getTransaction().commit();
            return true;
        } catch (Exception e) {
            rollback(entityManager);
            throw new DAOException("ERRO CADASTRANDO OBJETO ", e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public void excluir(E valor) throws DAOException {
        EntityManager entityManager = getEntityManager();
        try {
            entityManager.getTransaction().begin();
            T entity = consultar(entityManager, valor);
            if (entity != null) {
                entityManager.remove(entity);
            }
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            rollback(entityManager);
            throw new DAOException("ERRO EXCLUINDO OBJETO ", e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public void alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
        EntityManager entityManager = getEntityManager();
        try {
            entityManager.getTransaction().begin();
            T entityCadastrado = consultar(entityManager, getChave(entity));
            if (entityCadastrado != null) {
                atualiarDados(entity, entityCadastrado);
            }
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            rollback(entityManager);
            throw new DAOException("ERRO ALTERANDO OBJETO ", e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public T consultar(E valor) throws MaisDeUmRegistroException, TableException, DAOException {
        EntityManager entityManager = getEntityManager();
        try {
            return consultar(entityManager, valor);
        } catch (NonUniqueResultException e) {
            throw new MaisDeUmRegistroException("ENCONTRADO MAIS DE UM REGISTRO DE " + getTipoClasse().getSimpleName());
        } catch (Exception e) {
            throw new DAOException("ERRO CONSULTANDO OBJETO ", e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Collection<T> buscarTodos() throws DAOException {
        EntityManager entityManager = getEntityManager();
        try {
            String jpql = "SELECT entity FROM " + getTipoClasse().getSimpleName() + " entity";
            return entityManager.createQuery(jpql, getTipoClasse()).getResultList();
        } catch (Exception e) {
            throw new DAOException("ERRO LISTANDO OBJETOS ", e);
        } finally {
            entityManager.close();
        }
    }

    protected EntityManager getEntityManager() {
        return JpaUtil.getEntityManager();
    }

    private T consultar(EntityManager entityManager, E valor) throws TipoChaveNaoEncontradaException {
        String nomeCampoChave = getCampoChave(getTipoClasse()).getName();
        String jpql = "SELECT entity FROM " + getTipoClasse().getSimpleName() + " entity WHERE entity." + nomeCampoChave + " = :valor";
        TypedQuery<T> query = entityManager.createQuery(jpql, getTipoClasse());
        query.setParameter("valor", valor);

        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    private Field getCampoChave(Class<?> clazz) throws TipoChaveNaoEncontradaException {
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            if (field.isAnnotationPresent(TipoChave.class)) {
                return field;
            }
        }

        throw new TipoChaveNaoEncontradaException("Chave principal do objeto " + clazz + " nao encontrada");
    }

    private void rollback(EntityManager entityManager) {
        if (entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().rollback();
        }
    }
}
