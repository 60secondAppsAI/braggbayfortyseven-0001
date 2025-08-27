package com.braggbayfortyseven.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggbayfortyseven.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggbayfortyseven.domain.ReportedItem;
import com.braggbayfortyseven.dto.ReportedItemDTO;
import com.braggbayfortyseven.dto.ReportedItemSearchDTO;
import com.braggbayfortyseven.dto.ReportedItemPageDTO;
import com.braggbayfortyseven.service.ReportedItemService;
import com.braggbayfortyseven.dto.common.RequestDTO;
import com.braggbayfortyseven.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/reportedItem")
@RestController
public class ReportedItemController {

	private final static Logger logger = LoggerFactory.getLogger(ReportedItemController.class);

	@Autowired
	ReportedItemService reportedItemService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ReportedItem> getAll() {

		List<ReportedItem> reportedItems = reportedItemService.findAll();
		
		return reportedItems;	
	}

	@GetMapping(value = "/{reportedItemId}")
	@ResponseBody
	public ReportedItemDTO getReportedItem(@PathVariable Integer reportedItemId) {
		
		return (reportedItemService.getReportedItemDTOById(reportedItemId));
	}

 	@RequestMapping(value = "/addReportedItem", method = RequestMethod.POST)
	public ResponseEntity<?> addReportedItem(@RequestBody ReportedItemDTO reportedItemDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = reportedItemService.addReportedItem(reportedItemDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/reportedItems")
	public ResponseEntity<ReportedItemPageDTO> getReportedItems(ReportedItemSearchDTO reportedItemSearchDTO) {
 
		return reportedItemService.getReportedItems(reportedItemSearchDTO);
	}	

	@RequestMapping(value = "/updateReportedItem", method = RequestMethod.POST)
	public ResponseEntity<?> updateReportedItem(@RequestBody ReportedItemDTO reportedItemDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = reportedItemService.updateReportedItem(reportedItemDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
