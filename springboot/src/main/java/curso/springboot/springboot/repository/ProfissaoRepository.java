package curso.springboot.springboot.repository;

import org.springframework.data.repository.CrudRepository;

import org.springframework.transaction.annotation.Transactional;

import curso.springboot.springboot.model.Profissao;


@Transactional
public interface ProfissaoRepository extends CrudRepository<Profissao, Long> {
	
	

}
