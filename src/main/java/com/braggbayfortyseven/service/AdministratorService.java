package com.braggbayfortyseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbayfortyseven.domain.Administrator;
import com.braggbayfortyseven.dto.AdministratorDTO;
import com.braggbayfortyseven.dto.AdministratorSearchDTO;
import com.braggbayfortyseven.dto.AdministratorPageDTO;
import com.braggbayfortyseven.dto.AdministratorConvertCriteriaDTO;
import com.braggbayfortyseven.service.GenericService;
import com.braggbayfortyseven.dto.common.RequestDTO;
import com.braggbayfortyseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdministratorService extends GenericService<Administrator, Integer> {

	List<Administrator> findAll();

	ResultDTO addAdministrator(AdministratorDTO administratorDTO, RequestDTO requestDTO);

	ResultDTO updateAdministrator(AdministratorDTO administratorDTO, RequestDTO requestDTO);

    Page<Administrator> getAllAdministrators(Pageable pageable);

    Page<Administrator> getAllAdministrators(Specification<Administrator> spec, Pageable pageable);

	ResponseEntity<AdministratorPageDTO> getAdministrators(AdministratorSearchDTO administratorSearchDTO);
	
	List<AdministratorDTO> convertAdministratorsToAdministratorDTOs(List<Administrator> administrators, AdministratorConvertCriteriaDTO convertCriteria);

	AdministratorDTO getAdministratorDTOById(Integer administratorId);







}





