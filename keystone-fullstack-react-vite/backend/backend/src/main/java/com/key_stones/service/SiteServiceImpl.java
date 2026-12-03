package com.key_stones.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.key_stones.DTO.SiteDTO;
import com.key_stones.entity.Customer;
import com.key_stones.entity.Site;
import com.key_stones.repository.CustomerRepository;
import com.key_stones.repository.SiteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SiteServiceImpl implements SiteService{
	
	@Autowired
	private SiteRepository siteRepo;
	
	
	@Autowired
	private CustomerRepository customerRepo;
	
	
	
	public SiteDTO createSite(SiteDTO site) {
		
		Customer customer = customerRepo.findById(site.getCustomer_id())
				 .orElseThrow(()-> new RuntimeException("Customer not found"));
		
		/*
		 * 
		 * *
		 * 
		 * 	private String siteName;
	private Long lanNo;
	private String buildingName;
	private Long buildingNo;
	private Long floorNo;
	private Long roomNo;
	private String cityName;
	private String stateName;
	private String landMark;
	private String countryName;
	private Long zipCode;
		 */
		
//		Site sites= new Site();
//		sites.setSiteName(site.getSiteName());
//		sites.setBuildingName(site.getBuildingName());
//		sites.setBuildingNo(site.getBuildingNo());
//		sites.setRoomNo(site.getRoomNo());
//		sites.setFloorNo(site.getFloorNo());
//		sites.setLanNo(site.getLanNo());
//		sites.setCityName(site.getCityName());
//		sites.setStateName(site.getStateName());
//		sites.setCountryName(site.getCountryName());
//		sites.setZipCode(site.getZipCode());
//		sites.setLandMark(site.getLandMark());
//		siteRepo.save(sites);
		
		Site sites= new Site();
		sites.setSiteName(site.getSite_name());
		sites.setBuilding_name(site.getBuilding_name());
		sites.setBuildingNo(site.getBuilding_no());
		sites.setRoomNo(site.getRoom_no());
		sites.setFloorNo(site.getFloor_no());
		sites.setLanNo(site.getLan_no());
		sites.setCityName(site.getCity_name());
		sites.setStateName(site.getState_name());
		sites.setCountryName(site.getCountry_name());
		sites.setZipCode(site.getZip_code());
		sites.setLandMark(site.getLand_mark());
		sites.setCustomer(customer);

		siteRepo.save(sites);
		
		return mapToDTO(sites);
		
		
	}
	
	public SiteDTO updateSite(Long id,SiteDTO dtos) {
		
		Customer customer = customerRepo.findById(dtos.getCustomer_id())
				 .orElseThrow(()-> new RuntimeException("Customer not found"));
		
		
		Site site= siteRepo.findById(id).orElseThrow(()-> new RuntimeException("Site not found"));
		site.setSiteName(dtos.getSite_name());
		site.setCityName(dtos.getCity_name());
		site.setStateName(dtos.getState_name());
		site.setCountryName(dtos.getCountry_name());
		site.setZipCode(dtos.getZip_code());
		site.setBuilding_name(dtos.getBuilding_name());
		site.setCustomer(customer);
		site.setLanNo(dtos.getLan_no());
		siteRepo.save(site);
		
		return mapToDTO(site);
	}
	
	public SiteDTO getSite(Long id) {
		Site site= siteRepo.findById(id)
				 .orElseThrow(()-> new RuntimeException("Site not found"));
		
		return mapToDTO(site);
	}

	
	public List<SiteDTO>getAllSite(Long customerId){
		return siteRepo.findByCustomerId(customerId)
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());
	}
	
	public void deleteSite(Long id) {
		siteRepo.deleteById(id);
	}
	private SiteDTO mapToDTO(Site site) {
		
		SiteDTO dto= new SiteDTO();
		dto.setBuilding_name(site.getBuilding_name());
		dto.setBuilding_no(site.getBuildingNo());
		dto.setFloor_no(site.getFloorNo());
		dto.setRoom_no(site.getRoomNo());
		dto.setLand_mark(site.getLandMark());
		dto.setSite_name(site.getSiteName());
		dto.setCity_name(site.getCityName());
		dto.setState_name(site.getStateName());
		dto.setCountry_name(site.getCountryName());
		dto.setZip_code(site.getZipCode());
		dto.setCustomer_id(site.getCustomer().getId());
		
		return dto;
	}


	
	

}
