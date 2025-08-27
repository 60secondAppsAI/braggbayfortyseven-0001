package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.Administrator;





public interface AdministratorDAO extends GenericDAO<Administrator, Integer> {
  
	List<Administrator> findAll();
	






}


