package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.Discount;





public interface DiscountDAO extends GenericDAO<Discount, Integer> {
  
	List<Discount> findAll();
	






}


