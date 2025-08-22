package com.turkcell.repository;

import java.util.List;

public interface IRepository<T>{

    void save(T t);
    List<T> getAll();
    T getById(int id);

}
