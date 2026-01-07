package Luis.java.CRUD_springboot.servicio;

import java.util.List;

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
		
		return convertirModel(guardado);

	}
	
	public ModeloCliente putCliente(Long id, ModeloCliente model) {
		
		ClienteEntity entidad = repository.findById(id).orElseThrow(() -> new RuntimeException("No tenemos ningun registro con ese ID"));
		
		entidad.setAge(model.getAge());
		entidad.setName(model.getName());
		entidad.setLastName(model.getLastName());
		entidad.setEmail(model.getEmail());
		entidad.setPhone(model.getPhone());
		
		ClienteEntity actualizado = repository.save(entidad);
		
		return convertirModel(actualizado);
		
	}
	
	public String deleteCliente(Long id) {
	
			if(repository.existsById(id)) {
				repository.deleteById(id);
				return String.format("El objeto %s fue eliminado perfectamente.", id);

			}else {
				return String.format("No tenemos un objeto %s registrado.", id);
			}
		
	}
	
	public ModeloCliente getCliente(Long id) {
		ClienteEntity cliente  = repository.findById(id).orElseThrow(() -> new RuntimeException("No encontramos nada conese ID"));
		
		return convertirModel(cliente);
		
	}
	
	
	public List<ModeloCliente> getTodosLosClientes() {
		return repository.findAll().stream().map(this::convertirModel).toList();
	}
	
public List<ModeloCliente> getClienteByName(String name) {
		
		List<ModeloCliente> cliente = repository.findByName(name).stream().map(this::convertirModel).toList();
		if(!(cliente.isEmpty())) {
			return cliente;
			
		}else {
			throw new RuntimeException(String.format("No encontramos ningun usuario con ese nombre", name));
		}
	}
	
	
	private ModeloCliente  convertirModel(ClienteEntity enty) {
		
		ModeloCliente modelo  = new ModeloCliente();
		
		modelo.setID(enty.getID());
		modelo.setAge(enty.getAge());
		modelo.setEmail(enty.getEmail());
		modelo.setLastName(enty.getLastName());
		modelo.setName(enty.getName());
		modelo.setPhone(enty.getPhone());
		
		return modelo;
	}

}
