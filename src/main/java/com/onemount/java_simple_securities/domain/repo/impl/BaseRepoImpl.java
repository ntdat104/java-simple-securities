package com.onemount.java_simple_securities.domain.repo.impl;

import com.onemount.java_simple_securities.domain.repo.BaseRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
public class BaseRepoImpl<T, ID> extends SimpleJpaRepository<T, ID> implements BaseRepo<T, ID> {

    private final EntityManager entityManager;
    private final JpaEntityInformation<T, ?> entityInformation;

    private final int DEFAULT_BATCH_SIZE = 50;

    public BaseRepoImpl(JpaEntityInformation<T, ?> entityInformation, EntityManager entityManager) {
        super(entityInformation, entityManager);
        this.entityInformation = entityInformation;
        this.entityManager = entityManager;
    }

    // === SAVE METHODS ===
    @Override
    @Transactional
    public <S extends T> S baseSave(S entity) {
        return entityManager.merge(entity);
    }

    @Override
    @Transactional
    public <S extends T> List<S> baseSaveAll(List<S> entities) {
        return baseSaveAll(entities, DEFAULT_BATCH_SIZE); // default batch size
    }

    @Override
    @Transactional
    public <S extends T> List<S> baseSaveAll(List<S> entities, int batchSize) {
        List<S> result = new ArrayList<>(entities.size());
        int i = 0;
        for (S entity : entities) {
            result.add(entityManager.merge(entity));
            i++;
            if (i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }
        entityManager.flush();
        entityManager.clear();
        return result;
    }

    // === FIND METHODS ===
//    @Override
//    public List<T> baseFindAll() {
//        String jpql = "SELECT e FROM " + entityInformation.getEntityName() + " e";
//        TypedQuery<T> query = entityManager.createQuery(jpql, entityInformation.getJavaType());
//        return query.getResultList();
//    }
//
//    @Override
//    public Page<T> baseFindAll(Pageable pageable) {
//        List<T> content = entityManager.createQuery(
//                        "SELECT e FROM " + entityInformation.getEntityName() + " e", entityInformation.getJavaType())
//                .setFirstResult((int) pageable.getOffset())
//                .setMaxResults(pageable.getPageSize())
//                .getResultList();
//
//        Long total = entityManager.createQuery(
//                        "SELECT COUNT(e) FROM " + entityInformation.getEntityName() + " e", Long.class)
//                .getSingleResult();
//
//        return new PageImpl<>(content, pageable, total);
//    }
//
//    @Override
//    public Optional<T> baseFindById(Long id) {
//        return Optional.ofNullable(entityManager.find(entityInformation.getJavaType(), id));
//    }
//
//    @Override
//    public List<T> baseFindByIdIn(List<Long> ids) {
//        String jpql = "SELECT e FROM " + entityInformation.getEntityName() + " e WHERE e.id IN :ids";
//        return entityManager.createQuery(jpql, entityInformation.getJavaType())
//                .setParameter("ids", ids)
//                .getResultList();
//    }
//
//    @Override
//    public Optional<T> baseFindByUuid(String uuid) {
//        String jpql = "SELECT e FROM " + entityInformation.getEntityName() + " e WHERE e.uuid = :uuid";
//        List<T> result = entityManager.createQuery(jpql, entityInformation.getJavaType())
//                .setParameter("uuid", uuid)
//                .getResultList();
//        return result.stream().findFirst();
//    }
//
//    @Override
//    public List<T> baseFindByUuidIn(List<String> uuids) {
//        String jpql = "SELECT e FROM " + entityInformation.getEntityName() + " e WHERE e.uuid IN :uuids";
//        return entityManager.createQuery(jpql, entityInformation.getJavaType())
//                .setParameter("uuids", uuids)
//                .getResultList();
//    }
}
