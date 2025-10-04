package pe.edu.cibertec.ciberpass.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.cibertec.ciberpass.entity.Rol;
import pe.edu.cibertec.ciberpass.repository.RolRepository;
import pe.edu.cibertec.ciberpass.service.RolService;

@Service
public class RolServiceImpl implements RolService{
	
	@Autowired
	private RolRepository rolRepository;
	
	@Override
	public List<Rol> listarRoles() {
		return rolRepository.findAll();
	}

}
