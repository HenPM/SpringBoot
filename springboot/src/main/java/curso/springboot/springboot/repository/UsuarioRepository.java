package curso.springboot.springboot.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import curso.springboot.springboot.model.Usuario;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface UsuarioRepository extends CrudRepository<Usuario, UUID> {

	@Query("select u from Usuario u where u.login = :paramlogin")
	public Usuario FindUserByLogin( @Param("paramlogin") String login) ;
}
