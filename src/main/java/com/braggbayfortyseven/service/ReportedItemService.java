package com.braggbayfortyseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbayfortyseven.domain.ReportedItem;
import com.braggbayfortyseven.dto.ReportedItemDTO;
import com.braggbayfortyseven.dto.ReportedItemSearchDTO;
import com.braggbayfortyseven.dto.ReportedItemPageDTO;
import com.braggbayfortyseven.dto.ReportedItemConvertCriteriaDTO;
import com.braggbayfortyseven.service.GenericService;
import com.braggbayfortyseven.dto.common.RequestDTO;
import com.braggbayfortyseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReportedItemService extends GenericService<ReportedItem, Integer> {

	List<ReportedItem> findAll();

	ResultDTO addReportedItem(ReportedItemDTO reportedItemDTO, RequestDTO requestDTO);

	ResultDTO updateReportedItem(ReportedItemDTO reportedItemDTO, RequestDTO requestDTO);

    Page<ReportedItem> getAllReportedItems(Pageable pageable);

    Page<ReportedItem> getAllReportedItems(Specification<ReportedItem> spec, Pageable pageable);

	ResponseEntity<ReportedItemPageDTO> getReportedItems(ReportedItemSearchDTO reportedItemSearchDTO);
	
	List<ReportedItemDTO> convertReportedItemsToReportedItemDTOs(List<ReportedItem> reportedItems, ReportedItemConvertCriteriaDTO convertCriteria);

	ReportedItemDTO getReportedItemDTOById(Integer reportedItemId);







}





