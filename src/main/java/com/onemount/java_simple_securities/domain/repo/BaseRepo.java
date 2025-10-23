package com.onemount.java_simple_securities.domain.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;

@NoRepositoryBean // prevents Spring from creating an instance for this interface
public interface BaseRepo<T, ID> extends JpaRepository<T, ID> {
    // === SAVE METHODS ===
    <S extends T> S baseSave(S entity);

    <S extends T> List<S> baseSaveAll(List<S> entities);

    <S extends T> List<S> baseSaveAll(List<S> entities, int batchSize);

    // === FIND METHODS ===
//    List<T> baseFindAll();
//
//    Page<T> baseFindAll(Pageable pageable);
//
//    Optional<T> baseFindById(Long id);
//
//    List<T> baseFindByIdIn(List<Long> ids);
//
//    Optional<T> baseFindByUuid(String uuid);
//
//    List<T> baseFindByUuidIn(List<String> uuids);
}
