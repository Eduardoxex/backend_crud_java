package Luis.java.CRUD_springboot.model;


public class ModeloCliente {
	
	private Long id;
	private String name;
	private String lastName;
	private int age;
	private String phone;
	private String email;
	
	public ModeloCliente() {
		
	}
	
	public void setName(String name) {
		if(name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException(String.format("El nombre no puede ser nulo: %s", name));
		}else {
		this.name = name;
		}
	}
	
	
	public void setLastName(String lastName) {
		if(lastName == null || lastName.trim().isEmpty()) {
			throw new IllegalArgumentException(String.format("El apellido no puede ser nulo: %s", lastName));
		}else {
		this.lastName = lastName;
		}
	}

	public void setAge(int age) {
		 this.age = age;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public void setEmail(String email) {
		if(email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException(String.format("El email no puede ser nulo: %s", email));
		}else {
		this.email = email;
		}
	}

	
	
	
	public String getName() {
		return this.name;
	}
	
	public String getLastName() {
		return this.lastName;
	}

	public int getAge() {
		return this.age;
	}

	public String getPhone() {
		return this.phone;
	}
	
	public String getEmail() {
		return this.email;
	}
	
	
	public void setID(Long id) {
		this.id = id;
	}
	
	public Long getID() {
		return this.id;
	}

	

}
