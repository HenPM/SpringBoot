package curso.springboot.springboot.model;

import java.io.Serializable;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Profissao implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	 @GeneratedValue(generator = "serial_gen")
    @SequenceGenerator(name = "serial_gen",initialValue = 1)
	private Long id;
	
	private String nome;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	
	
	
	

}
