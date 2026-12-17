package com.tienditadonpepe.dao;

import java.util.List;

/** Contrato base del patrón DAO. */
public interface ICrudDAO<T, ID> {
    void create(T entidad);

    T read(ID id);

    List<T> readAll();

    void update(T entidad);

    void delete(ID id);
}
