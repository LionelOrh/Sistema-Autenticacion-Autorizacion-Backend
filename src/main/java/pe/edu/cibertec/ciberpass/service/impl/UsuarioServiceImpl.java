package pe.edu.cibertec.ciberpass.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.cibertec.ciberpass.entity.Opcion;
import pe.edu.cibertec.ciberpass.entity.Rol;
import pe.edu.cibertec.ciberpass.entity.Usuario;
import pe.edu.cibertec.ciberpass.repository.UsuarioRepository;
import pe.edu.cibertec.ciberpass.service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService{

	@Autowired
	private UsuarioRepository repository;
	 
	
	@Override
	public List<Opcion> traerEnlacesDeUsuario(int idUsuario) {
		return repository.traerEnlacesDeUsuario(idUsuario);
	}

	@Override
	public List<Rol> traerRolesDeUsuario(int idUsuario) {
		return repository.traerRolesDeUsuario(idUsuario);
	}

	@Override
	public Usuario buscaPorLogin(String login) {
		return repository.findByLogin(login);
	}

	@Override
	public Usuario buscaPorId(int idUsuario) {
		return repository.findById(idUsuario).orElse(null);
	}

	@Override
	public Usuario authenticate(String login, String password) {
		 return repository.findByLoginAndPassword(login, password);
	}

  
	 @Override
	 public Usuario buscarPorNumeroDocumento(String numDoc) {
	     return repository.findByNumDoc(numDoc)
	                      .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
	 }

}
