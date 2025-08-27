package com.braggbayfortyseven.dao;

import java.util.List;

import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.domain.Watchlist;





public interface WatchlistDAO extends GenericDAO<Watchlist, Integer> {
  
	List<Watchlist> findAll();
	






}


