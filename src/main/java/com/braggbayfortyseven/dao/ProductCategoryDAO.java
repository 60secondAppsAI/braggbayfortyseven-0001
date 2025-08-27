package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.ProductCategory;





public interface ProductCategoryDAO extends GenericDAO<ProductCategory, Integer> {
  
	List<ProductCategory> findAll();
	






}


