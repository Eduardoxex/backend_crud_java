package Luis.java.CRUD_springboot.controller;
import Luis.java.CRUD_springboot.model.*;
import Luis.java.CRUD_springboot.servicio.ServicioCliente;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("negocio")
public class CrudController {
	private final ServicioCliente service;
	
	public CrudController(ServicioCliente service) {
		this.service = service;
	}
	
	@GetMapping("clientes/{id}")
	public String getCliente(@PathVariable int id) {
		return Integer.toString(id);
	}
	
	@GetMapping("clientes")
	public String getClienteName() {
		
		return "hh";
	}
	
	@PostMapping("clientes")
	public ModeloCliente addCliente(@RequestBody ModeloCliente cliente)throws Exception {
		ModeloCliente respuesta = service.addCliente(cliente);
		if(respuesta != null) {
		return cliente;}
		else {
			throw new Exception("La informacion no pudo ser procesada de manera exitosa");
		}
	}
	
	@PutMapping("clientes/{id}")
	public ModeloCliente putCliente(@PathVariable Long id, @RequestBody ModeloCliente cliente) throws Exception {
		ModeloCliente respuesta = service.putCLiente(id, cliente);
		if(respuesta != null) {
		return respuesta;
		}else {
			throw new Exception("Optuvimos un pequeno error antes de devolver la informacion");
		}
		
	}
	
	@DeleteMapping("cliente/{id}")
	public String cDeleteCliente(@PathVariable int id) {
		return "aa";
	}

}
