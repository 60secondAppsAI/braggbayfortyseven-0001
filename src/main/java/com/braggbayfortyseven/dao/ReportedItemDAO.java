package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.ReportedItem;





public interface ReportedItemDAO extends GenericDAO<ReportedItem, Integer> {
  
	List<ReportedItem> findAll();
	






}


