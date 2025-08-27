package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.Feedback;





public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	






}


