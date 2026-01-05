package Luis.java.CRUD_springboot.servicio;

import org.springframework.stereotype.Service;
import Luis.java.CRUD_springboot.repository.ClienteRepository;
import Luis.java.CRUD_springboot.entity.ClienteEntity;

import Luis.java.CRUD_springboot.model.ModeloCliente;

@Service
public class ServicioCliente {
	
	private ClienteRepository repository;
	
	public ServicioCliente(ClienteRepository repository) {
		this.repository = repository;
	}
	
	
	public ModeloCliente addCliente(ModeloCliente model) {
		ClienteEntity entidad = new ClienteEntity();
		entidad.setName(model.getName());
		entidad.setLastName(model.getLastName());
		entidad.setEmail(model.getEmail());
		entidad.setPhone(model.getPhone());
		entidad.setAge(model.getAge());
		
		ClienteEntity guardado = repository.save(entidad);
		
		//ComvertirModel(guardado);
		return model;
	}
	
	public ModeloCliente putCLiente(Long id, ModeloCliente model) {
		
		ClienteEntity entidad = repository.getById(id);
		
		entidad.setAge(model.getAge());
		entidad.setName(model.getName());
		entidad.setLastName(model.getLastName());
		entidad.setEmail(model.getEmail());
		entidad.setPhone(model.getPhone());
		
		ClienteEntity actualizado = repository.save(entidad);
		
		//return convertiModel(actualizado);
		
		return model;
	}
	
	
	//public convertirModel() {}

}
