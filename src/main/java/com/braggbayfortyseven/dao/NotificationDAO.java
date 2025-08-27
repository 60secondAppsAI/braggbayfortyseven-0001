package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


