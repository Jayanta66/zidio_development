package com.key_stones.service;

import java.util.List;

import com.key_stones.entity.Technician;

public interface TechnicianService {

	public Technician createtechnician(Technician technician);
	public Technician getTechnician(Long id);
	public List<Technician> getAllTechnician();
	public Technician updateTechnician(Long id, Technician technician);
	public void deleteTechnician(Long id);
}
