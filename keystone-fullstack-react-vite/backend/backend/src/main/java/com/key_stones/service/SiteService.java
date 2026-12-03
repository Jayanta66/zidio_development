package com.key_stones.service;

import java.util.List;

import com.key_stones.DTO.SiteDTO;
import com.key_stones.entity.Site;

public interface SiteService {
	
	public SiteDTO createSite(SiteDTO site); 
	
	public SiteDTO updateSite(Long siteId,SiteDTO sites);
	
	public SiteDTO getSite(Long id);
	
	public List<SiteDTO> getAllSite(Long customer_id);
	
	public void deleteSite(Long id);
	

}