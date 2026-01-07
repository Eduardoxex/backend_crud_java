package Luis.java.CRUD_springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.stereotype.Repository;

import Luis.java.CRUD_springboot.entity.ClienteEntity;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long>{
List<ClienteEntity> findByName(String name);
}
