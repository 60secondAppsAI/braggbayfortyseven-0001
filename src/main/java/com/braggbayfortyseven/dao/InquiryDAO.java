package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.Inquiry;





public interface InquiryDAO extends GenericDAO<Inquiry, Integer> {
  
	List<Inquiry> findAll();
	






}


