package curso.springboot.springboot.repository;


import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import curso.springboot.springboot.model.Pessoa;
@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, UUID>  {

	@Query( "select p from Pessoa p where p.nome ilike %:nomeparam%")
	public List<Pessoa> findPessoabyName(@Param("nomeparam") String nome);
	
	@Query( "select p from Pessoa p where p.sexopessoa ilike %:sexoparam%")
	public List<Pessoa> findPessoabySexo(@Param("sexoparam") String sexo);
	
	@Query( "select p from Pessoa p where p.nome ilike %:nomeparam% and p.sexopessoa = :sexoparam  ")
	public List<Pessoa> findPessoabyNameSexo(@Param("nomeparam") String nome, @Param("sexoparam") String sexo);
	
	
	default Page<Pessoa> findPessoaByNamePage (String nome, Pageable pageable){
		
		Pessoa pessoa = new Pessoa();
		pessoa.setNome(nome);
		
		ExampleMatcher exampleMatcher = ExampleMatcher.matchingAny()
				.withMatcher("nome", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase() );
		
		Example<Pessoa> example = Example.of(pessoa, exampleMatcher);
		
		Page<Pessoa> page = findAll(example, pageable);
		
		return page;
		
	}
	
default Page<Pessoa> findPessoaBySexoPage (String nome, String sexopessoa, Pageable pageable){
		
		Pessoa pessoa = new Pessoa();
		if (nome != null && !nome.trim().isEmpty()) {
	        pessoa.setNome(nome.trim());
	    } else {
	        pessoa.setNome(null);
	    }

	    // Garante que o sexo não esteja vazio
	    if (sexopessoa != null && !sexopessoa.trim().isEmpty()) {
	        pessoa.setSexopessoa(sexopessoa.trim());
	    } else {
	        pessoa.setSexopessoa(null);
	    }
		ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll()
				.withIgnoreNullValues()
				.withMatcher("nome", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase() )
		    .withMatcher("sexopessoa", ExampleMatcher.GenericPropertyMatchers.exact().ignoreCase() );
		
		Example<Pessoa> example = Example.of(pessoa, exampleMatcher);
		
		Page<Pessoa> page = findAll(example, pageable);
		
		return page;
		
	}
	
	
}
