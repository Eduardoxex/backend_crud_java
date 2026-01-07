package Luis.java.CRUD_springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name= "clientes")
public class ClienteEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE,
	generator = "clinete_seq")
	@SequenceGenerator(
			name = "cliente_seq",
			sequenceName = "CLIENTE_SEQ",
			allocationSize = 1
			)
	@Column(name = "cliente_id")
	private Long id;
	@Column(name = "nombre")
	private String name;
	private String lastName;
	private int age;
	private String phone;
	private String email;
	
	
	public void setName(String name) { this.name = name;}
	public void setLastName(String lastName) {this.lastName = lastName;};
	public void setAge(int age) {this.age = age;}
	public void setPhone(String phone) {this.phone = phone;}
	public void setEmail(String email) {this.email = email;}
	
	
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
	
	public Long getID() {
		return this.id;
	}
	
	
	
	public ClienteEntity() {}

}
