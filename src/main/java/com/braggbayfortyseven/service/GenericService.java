package com.braggbayfortyseven.service;

import com.braggbayfortyseven.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}