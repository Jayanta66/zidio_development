package com.key_stones.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.key_stones.entity.Technician;
import com.key_stones.repository.TechnicianRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TechnicianServiceImpl implements TechnicianService {

	@Autowired
	private TechnicianRepository technicianRepo;
	
	@Transactional
	@Override
	public Technician createtechnician(Technician technician) {

		if(technicianRepo.existsByEmpCode(technician.getEmpCode())) {
			throw new RuntimeException("Emp code already exist");
		}
		
		if(technicianRepo.existsByEmail(technician.getEmail())) {
			throw new RuntimeException("Emp email already exist");
		}
		
		technician.setId(technician.getId());
		technician.setActive(true);
		return technicianRepo.save(technician);
	}

	@Transactional(readOnly=true)
	@Override
	public Technician getTechnician(Long id) {
		// TODO Auto-generated method stub
		return technicianRepo.findById(id).orElseThrow(
				()-> new RuntimeException("Technician not found"+id)
				);
	}

	@Transactional(readOnly=true)
	@Override
	public List<Technician> getAllTechnician() {
		// TODO Auto-generated method stub
		return technicianRepo.findAll();
	}

	@Override
	public Technician updateTechnician(Long id, Technician technician) {

		Technician existing = getTechnician(id);
//		if(!existing.getEmail().equalsIgnoreCase(technician.getEmail() && technicianRepo.existsByEmail(technician.getEmail()))) {
//			throw new RuntimeException("Email already exist");
//		}
		
		existing.setName(technician.getName());
		existing.setEmail(technician.getEmail());
		existing.setPhone(technician.getPhone());
		existing.setSpecialization(technician.getSpecialization());
		existing.setAvialableStatus(technician.getAvialableStatus());
		existing.setCity(technician.getCity());
		existing.setState(technician.getState());
		existing.setZipCode(technician.getZipCode());
		
		return technicianRepo.save(existing);
	}

	@Override
	public void deleteTechnician(Long id) {

		Technician technician = getTechnician(id);
	//	technician.setActive(false);
	//	technicianRepo.save(technician);
		technicianRepo.deleteById(id);

	}

}
