package curso.springboot.springboot.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import curso.springboot.springboot.model.Telefone;

@Repository
public interface TelefoneRepository extends CrudRepository<Telefone, UUID> {
	
	@Query("select t from Telefone t where t.pessoa.id = :paramid ")
	public List<Telefone> getTelefones(@Param("paramid") UUID id);

}
