package com.braggbayfortyseven.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggbayfortyseven.dao.GenericDAO;
import com.braggbayfortyseven.service.GenericService;
import com.braggbayfortyseven.service.impl.GenericServiceImpl;
import com.braggbayfortyseven.dao.ReportedItemDAO;
import com.braggbayfortyseven.domain.ReportedItem;
import com.braggbayfortyseven.dto.ReportedItemDTO;
import com.braggbayfortyseven.dto.ReportedItemSearchDTO;
import com.braggbayfortyseven.dto.ReportedItemPageDTO;
import com.braggbayfortyseven.dto.ReportedItemConvertCriteriaDTO;
import com.braggbayfortyseven.dto.common.RequestDTO;
import com.braggbayfortyseven.dto.common.ResultDTO;
import com.braggbayfortyseven.service.ReportedItemService;
import com.braggbayfortyseven.util.ControllerUtils;





@Service
public class ReportedItemServiceImpl extends GenericServiceImpl<ReportedItem, Integer> implements ReportedItemService {

    private final static Logger logger = LoggerFactory.getLogger(ReportedItemServiceImpl.class);

	@Autowired
	ReportedItemDAO reportedItemDao;

	


	@Override
	public GenericDAO<ReportedItem, Integer> getDAO() {
		return (GenericDAO<ReportedItem, Integer>) reportedItemDao;
	}
	
	public List<ReportedItem> findAll () {
		List<ReportedItem> reportedItems = reportedItemDao.findAll();
		
		return reportedItems;	
		
	}

	public ResultDTO addReportedItem(ReportedItemDTO reportedItemDTO, RequestDTO requestDTO) {

		ReportedItem reportedItem = new ReportedItem();

		reportedItem.setReportedItemId(reportedItemDTO.getReportedItemId());


		reportedItem.setReportReason(reportedItemDTO.getReportReason());


		reportedItem.setReportDate(reportedItemDTO.getReportDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		reportedItem = reportedItemDao.save(reportedItem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ReportedItem> getAllReportedItems(Pageable pageable) {
		return reportedItemDao.findAll(pageable);
	}

	public Page<ReportedItem> getAllReportedItems(Specification<ReportedItem> spec, Pageable pageable) {
		return reportedItemDao.findAll(spec, pageable);
	}

	public ResponseEntity<ReportedItemPageDTO> getReportedItems(ReportedItemSearchDTO reportedItemSearchDTO) {
	
			Integer reportedItemId = reportedItemSearchDTO.getReportedItemId(); 
 			String reportReason = reportedItemSearchDTO.getReportReason(); 
   			String sortBy = reportedItemSearchDTO.getSortBy();
			String sortOrder = reportedItemSearchDTO.getSortOrder();
			String searchQuery = reportedItemSearchDTO.getSearchQuery();
			Integer page = reportedItemSearchDTO.getPage();
			Integer size = reportedItemSearchDTO.getSize();

	        Specification<ReportedItem> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, reportedItemId, "reportedItemId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, reportReason, "reportReason"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("reportReason")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ReportedItem> reportedItems = this.getAllReportedItems(spec, pageable);
		
		//System.out.println(String.valueOf(reportedItems.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(reportedItems.getTotalPages()));
		
		List<ReportedItem> reportedItemsList = reportedItems.getContent();
		
		ReportedItemConvertCriteriaDTO convertCriteria = new ReportedItemConvertCriteriaDTO();
		List<ReportedItemDTO> reportedItemDTOs = this.convertReportedItemsToReportedItemDTOs(reportedItemsList,convertCriteria);
		
		ReportedItemPageDTO reportedItemPageDTO = new ReportedItemPageDTO();
		reportedItemPageDTO.setReportedItems(reportedItemDTOs);
		reportedItemPageDTO.setTotalElements(reportedItems.getTotalElements());
		return ResponseEntity.ok(reportedItemPageDTO);
	}

	public List<ReportedItemDTO> convertReportedItemsToReportedItemDTOs(List<ReportedItem> reportedItems, ReportedItemConvertCriteriaDTO convertCriteria) {
		
		List<ReportedItemDTO> reportedItemDTOs = new ArrayList<ReportedItemDTO>();
		
		for (ReportedItem reportedItem : reportedItems) {
			reportedItemDTOs.add(convertReportedItemToReportedItemDTO(reportedItem,convertCriteria));
		}
		
		return reportedItemDTOs;

	}
	
	public ReportedItemDTO convertReportedItemToReportedItemDTO(ReportedItem reportedItem, ReportedItemConvertCriteriaDTO convertCriteria) {
		
		ReportedItemDTO reportedItemDTO = new ReportedItemDTO();
		
		reportedItemDTO.setReportedItemId(reportedItem.getReportedItemId());

	
		reportedItemDTO.setReportReason(reportedItem.getReportReason());

	
		reportedItemDTO.setReportDate(reportedItem.getReportDate());

	

		
		return reportedItemDTO;
	}

	public ResultDTO updateReportedItem(ReportedItemDTO reportedItemDTO, RequestDTO requestDTO) {
		
		ReportedItem reportedItem = reportedItemDao.getById(reportedItemDTO.getReportedItemId());

		reportedItem.setReportedItemId(ControllerUtils.setValue(reportedItem.getReportedItemId(), reportedItemDTO.getReportedItemId()));

		reportedItem.setReportReason(ControllerUtils.setValue(reportedItem.getReportReason(), reportedItemDTO.getReportReason()));

		reportedItem.setReportDate(ControllerUtils.setValue(reportedItem.getReportDate(), reportedItemDTO.getReportDate()));



        reportedItem = reportedItemDao.save(reportedItem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ReportedItemDTO getReportedItemDTOById(Integer reportedItemId) {
	
		ReportedItem reportedItem = reportedItemDao.getById(reportedItemId);
			
		
		ReportedItemConvertCriteriaDTO convertCriteria = new ReportedItemConvertCriteriaDTO();
		return(this.convertReportedItemToReportedItemDTO(reportedItem,convertCriteria));
	}







}
