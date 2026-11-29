package curso.springboot.springboot.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.ColumnDefault;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
public class Pessoa implements Serializable {

	private static final long serialVersionUID = 1L;
	
	

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
    @NotNull(message = "Nome não pode ser Null")
	@NotEmpty(message = "Nome não pode ser Vazio")
	private String nome;

    @NotNull(message = "Sobrenome não pode ser Null")
	@NotEmpty(message = "Sobrenome não pode ser Vazio")
	private String sobrenome;
	
    @Min(value = 18, message = "Valor minimo não digitado")
	@ColumnDefault(value = "0")
	private int idade;
	
	
	@OneToMany(mappedBy = "pessoa", orphanRemoval = true, cascade = CascadeType.ALL)
	private List<Telefone> telefones;
	
	 @NotNull(message = "CEP não pode ser Null")
		@NotEmpty(message = "CEP não pode ser Vazio")
	private String cep;
	
	private String rua;
	
	private String bairro;
	
	private String cidade;
	
	private String uf;
	

	@NotEmpty(message = "Sexo não Pode Ser Vazio")	
	@Pattern(regexp = "MASCULINO|FEMININO", message = "Sexo Invalido")
	 @Column(length = 10)
	private String sexopessoa;
	
	@ManyToOne
	private Profissao profissao; 
	
	@Enumerated(EnumType.STRING)
	private Cargo cargo;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Temporal(TemporalType.DATE)
	private Date dataNascimento;
	
	@Lob
	
	private byte[] curiculo;
	
	
	private String NameFileCurriculo;
	private String TipoFileCurriculo;
	
	
	
	
	
	public String getNameFileCurriculo() {
		return NameFileCurriculo;
	}

	public void setNameFileCurriculo(String nameFileCurriculo) {
		NameFileCurriculo = nameFileCurriculo;
	}

	public String getTipoFileCurriculo() {
		return TipoFileCurriculo;
	}

	public void setTipoFileCurriculo(String tipoFileCurriculo) {
		TipoFileCurriculo = tipoFileCurriculo;
	}

	public Date getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public byte[] getCuriculo() {
		return curiculo;
	}

	public void setCuriculo(byte[] curiculo) {
		this.curiculo = curiculo;
	}

	public void setProfissao(Profissao profissao) {
		this.profissao = profissao;
	}
	
	public Profissao getProfissao() {
		return profissao;
	}
	
	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}
	
	public Cargo getCargo() {
		return cargo;
	}
	
	 public void setSexopessoa(String sexopessoa) {
		this.sexopessoa = sexopessoa;
	}
	 
	 public String getSexopessoa() {
		return sexopessoa;
	}
	
	public List<Telefone> getTelefones() {
		return telefones;
	}

	public void setTelefones(List<Telefone> telefones) {
		this.telefones = telefones;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getRua() {
		return rua;
	}

	public void setRua(String rua) {
		this.rua = rua;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public int getIdade() {
		return idade;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSobrenome() {
		return sobrenome;
	}

	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}



}
