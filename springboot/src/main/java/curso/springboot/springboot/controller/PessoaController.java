package curso.springboot.springboot.controller;


import curso.springboot.springboot.repository.ProfissaoRepository;

import java.io.IOException;
import java.net.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import curso.springboot.springboot.model.Pessoa;
import curso.springboot.springboot.model.Telefone;
import curso.springboot.springboot.repository.PessoaRepository;
import curso.springboot.springboot.repository.TelefoneRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;


@Controller
public class PessoaController {
	
	private final ProfissaoRepository profissaoRepository;

	private final PessoaRepository pessoaRepository;
	
	private final TelefoneRepository telefoneRepository;

	private final ReportUtil reportUtil;

	PessoaController(PessoaRepository pessoaRepository,
			TelefoneRepository telefoneRepository, ReportUtil reportUtil, ProfissaoRepository profissaoRepository) {
		this.pessoaRepository = pessoaRepository;
		this.telefoneRepository = telefoneRepository;
		this.reportUtil = reportUtil;
		 this.profissaoRepository = profissaoRepository;
	}
	

	
	
	@GetMapping("/cadastropessoa")
	public ModelAndView inicio() {
		ModelAndView modelAndView = new ModelAndView("./cadastro/cadastropessoa");
		
		 
		modelAndView.addObject("pessoas", pessoaRepository.findAll(PageRequest.of(0, 5, Sort.by("nome"))));
		 modelAndView.addObject("pessoaobj", new Pessoa());
		 modelAndView.addObject("profissao", profissaoRepository.findAll());
		return modelAndView;
	}
	
	@GetMapping("/pessoaspag")
	public ModelAndView PaginarPessoa(@PageableDefault(size = 5) Pageable pageable , ModelAndView model,
			@RequestParam("nomepesquisa") String nomepesquisa, @RequestParam("pesqsexo") String sexo) {
		
		Page<Pessoa> page = pessoaRepository.findPessoaBySexoPage(nomepesquisa,sexo, pageable);
		 model.addObject("pessoaobj", new Pessoa());
		 model.addObject("profissao", profissaoRepository.findAll());
		model.addObject("pessoas", page);
		model.setViewName("./cadastro/cadastropessoa");
		
		return model;
	}
	
	@PostMapping(value="**/salvarpessoa",
			consumes= {"multipart/form-data"})
	public ModelAndView salvarpessoa(@Valid Pessoa pessoa, BindingResult bindingResult, final MultipartFile file) throws IOException {
		
		pessoa.setTelefones(telefoneRepository.getTelefones(pessoa.getId()));
		
		if(bindingResult.hasErrors()) {
			ModelAndView andView = new ModelAndView("./cadastro/cadastropessoa");
			
			 andView.addObject("pessoas", pessoaRepository.findAll(PageRequest.of(0, 5, Sort.by("nome"))));
			 andView.addObject("pessoaobj", pessoa);
			 andView.addObject("profissao", profissaoRepository.findAll());
		/*	 List<String> msg = new ArrayList<String>(); 
			 bindingResult.getAllErrors().forEach(bi ->   msg.add(bi.getDefaultMessage()));*/
			 andView.addObject("msg", bindingResult.getAllErrors().get(0).getDefaultMessage());
			 return andView;
			
		}
		
		if(file.getSize() >0) {
			
			pessoa.setCuriculo(file.getBytes());
			pessoa.setNameFileCurriculo(file.getOriginalFilename());
			pessoa.setTipoFileCurriculo(file.getContentType());
		}else {
			if(pessoa.getId() != null) {
				Pessoa pessoaTemp = pessoaRepository.findById(pessoa.getId()).get();
				
				pessoa.setCuriculo(pessoaTemp.getCuriculo());
				pessoa.setNameFileCurriculo(pessoaTemp.getNameFileCurriculo());
				pessoa.setTipoFileCurriculo(pessoaTemp.getTipoFileCurriculo());
			}
		}
		
		
		pessoaRepository.save(pessoa);
		
		ModelAndView andView = new  ModelAndView("./cadastro/cadastropessoa");
		
		 andView.addObject("pessoas", pessoaRepository.findAll(PageRequest.of(0, 5, Sort.by("nome"))));
		 andView.addObject("pessoaobj", new Pessoa());
		 andView.addObject("profissao", profissaoRepository.findAll());
		 return andView;
	}
	
	@GetMapping("**/listarpessoas")
	public ModelAndView listarpessoas() {
		
		ModelAndView andView = new  ModelAndView("./cadastro/cadastropessoa");
		
		 
		 andView.addObject("pessoas", pessoaRepository.findAll(PageRequest.of(0, 5, Sort.by("nome"))));
		 andView.addObject("pessoaobj", new Pessoa());
		 andView.addObject("profissao", profissaoRepository.findAll());
		 return andView;
		
	}
	
	
	
	/*
	  // Busca o objeto que contém o byte[] do banco de dados
        Produto produto = repository.findById(1L).orElseThrow();
        
        byte[] imagemBytes = produto.getFoto(); // Seu atributo byte[]

        if (imagemBytes != null && imagemBytes.length > 0) {
            // Converte o array de bytes para String Base64
            String imagemBase64 = Base64.getEncoder().encodeToString(imagemBytes);
            model.addAttribute("imagemBase64", imagemBase64);
        }*/
	
	
	@GetMapping("/editarpessoa/{idpessoa}")
	public ModelAndView editarpessoa(@PathVariable("idpessoa") UUID idpessoa) {
		
		
		
	     Optional<Pessoa> pessoa = pessoaRepository.findById(idpessoa);
	     
	     if (pessoa.isEmpty()) {
	         return new ModelAndView("redirect:/listarpessoas"); 
	     }
		ModelAndView modelAndView = new ModelAndView("./cadastro/cadastropessoa");
		
		 modelAndView.addObject("pessoaobj", pessoa.get());
		 modelAndView.addObject("profissao", profissaoRepository.findAll());
		 modelAndView.addObject("pessoas", Page.empty());
		return modelAndView;
	}
	
	
	@GetMapping("/removerpessoa/{idpessoa}")
	public ModelAndView excluirpessoa(@PathVariable("idpessoa") UUID idpessoa) {
		
		
		if(idpessoa != null ) {
		pessoaRepository.deleteById(idpessoa);
		}
	  ModelAndView modelAndView = new ModelAndView("./cadastro/cadastropessoa");
		
		 modelAndView.addObject("pessoaobj", new Pessoa());
		 modelAndView.addObject("pessoas", pessoaRepository.findAll(PageRequest.of(0, 5, Sort.by("nome"))));
		return modelAndView;
	}
	
	
	@PostMapping("**/pesquisarpessoa")
	public ModelAndView pesquisar( @RequestParam("nomepesquisa") String nome,
			 @RequestParam("pesqsexo") String pesqsexo, @PageableDefault(size = 5, sort = {"nome"} ) Pageable pageable) {
		
		Page<Pessoa> pessoas = null;
		
		if(pesqsexo != null && !pesqsexo.isEmpty()) {
			pessoas = pessoaRepository.findPessoaBySexoPage(nome.trim(), pesqsexo.trim(), pageable);
		}else {
			pessoas = pessoaRepository.findPessoaByNamePage(nome.trim(), pageable);
		}
		ModelAndView modelAndView = new ModelAndView("./cadastro/cadastropessoa");
		 
		 modelAndView.addObject("pessoaobj", new Pessoa());
		 modelAndView.addObject("nomepesquisa", nome);
		 modelAndView.addObject("pesqsexo", pesqsexo);
		 if(nome!= null && !nome.isEmpty()) {
		 modelAndView.addObject("pessoas", pessoas);
		 }else {
			 modelAndView.addObject("pessoas", Page.empty());
		 }
		 
		 
		 return modelAndView;
		
	}
	
	
	@GetMapping("**/pesquisarpessoa")
	public void pesquisar( @RequestParam("nomepesquisa") String nome,
			 @RequestParam("pesqsexo") String pesqsexo,
			 HttpServletRequest request,
			 HttpServletResponse response) throws Exception {
		
     List<Pessoa> pessoas = new ArrayList<Pessoa>();
		
 	if (pesqsexo != null && !pesqsexo.isEmpty()
			&& nome != null && !nome.isEmpty()) {/*Busca por nome e sexo*/
		
		pessoas = pessoaRepository.findPessoabyNameSexo(nome, pesqsexo);
		
	}else if (nome != null && !nome.isEmpty()) {/*Busca somente por nome*/
		
		pessoas = pessoaRepository.findPessoabyName(nome);
		
	}
else if (pesqsexo != null && !pesqsexo.isEmpty()) {/*Busca somente por sexo*/
	
	pessoas = pessoaRepository.findPessoabySexo(pesqsexo);
	
}
else {
			Iterable<Pessoa> interable = pessoaRepository.findAll();
			interable.forEach(pessoas::add);
		}
		
		
		/*Chame o serviço que faz a geracao do relatorio*/
		byte[] pdf = reportUtil.gerarRelatorioPDF(pessoas, "Pessoa", request.getServletContext());
		
	    /*Tamanho da resposta*/
		response.setContentLength(pdf.length);
		
		/*Definir na resposta o tipo de arquivo*/
		response.setContentType("application/octet-stream");
		
		/*Definir o cabe�alho da resposta*/
		String headerKey = "Content-Disposition";
		String headerValue = String.format("attachment; filename=\"%s\"", "relatorio.pdf");
		response.setHeader(headerKey, headerValue);

	    response.getOutputStream().write(pdf);
	    response.getOutputStream().flush();
	}
	@GetMapping("**/donwloadcurriculo/{idpessoa}")
	public void DonwloadCurriculo(@PathVariable("idpessoa") UUID idpessoa, HttpServletResponse response) throws IOException {
		
		Pessoa pessoa = pessoaRepository.findById(idpessoa).get();
		
		if(pessoa.getCuriculo() != null) {
			
			response.setContentLength(pessoa.getCuriculo().length);
			
			response.setContentType(pessoa.getTipoFileCurriculo());
			
			String headerKey = "Content-Diposition";
			String headerValue = String.format("attachment; filename=\"%s\"", pessoa.getNameFileCurriculo());
			response.setHeader(headerKey, headerValue);
			
			response.getOutputStream().write(pessoa.getCuriculo());
		}
		
	}
	
	
	@GetMapping("/telefones/{idpessoa}")
	public ModelAndView telefonespessoa(@PathVariable("idpessoa") UUID idpessoa) {
		
		
		
	     Optional<Pessoa> pessoa = pessoaRepository.findById(idpessoa);
	     
	     if (pessoa.isEmpty()) {
	         return new ModelAndView("redirect:/listarpessoas"); 
	     }
		ModelAndView modelAndView = new ModelAndView("./cadastro/telefones");
		modelAndView.addObject("telefones", telefoneRepository.getTelefones(idpessoa));
		 modelAndView.addObject("pessoaobj", pessoa.get());
		
		return modelAndView;
	}
	
	@PostMapping("**/addfonepessoa/{pessoaid}")
	public ModelAndView addFonePessoa(@Valid Telefone telefone, BindingResult bindingResult, @PathVariable("pessoaid") UUID idpessoa) {
		
		Pessoa pessoa = pessoaRepository.findById(idpessoa).get();
		if(bindingResult.hasErrors()) {
			ModelAndView modelAndView = new ModelAndView("./cadastro/telefones");
			modelAndView.addObject("pessoaobj", pessoa);
			modelAndView.addObject("telefones", telefoneRepository.getTelefones(idpessoa));
			
			 List<String> msg = new ArrayList<String>(); 
			 bindingResult.getAllErrors().forEach(bi -> msg.add(bi.getDefaultMessage()));
			
			modelAndView.addObject("msg",msg);
			
			return modelAndView;
			
		}
		
		/* validação manual 
		if(telefone != null && telefone.getNumero().isEmpty() || telefone.getTipo().isEmpty()) {
			ModelAndView modelAndView = new ModelAndView("./cadastro/telefones");
			modelAndView.addObject("pessoaobj", pessoa);
			modelAndView.addObject("telefones", telefoneRepository.getTelefones(idpessoa));
			
			 List<String> msg = new ArrayList<String>(); 
			 
			 if(telefone.getNumero().isEmpty()) {
			 msg.add("Informe Telefone");
			 }
			 
			 if(telefone.getNumero().isEmpty()) {
				 msg.add("Informe tipo");
				 }
			
			 modelAndView.addObject("msg",msg);
			 return modelAndView;
			
		}
		*/
		
		telefone.setPessoa(pessoa);
		
		telefoneRepository.save(telefone);
		ModelAndView modelAndView = new ModelAndView("./cadastro/telefones");
		modelAndView.addObject("pessoaobj", pessoa);
		modelAndView.addObject("telefones", telefoneRepository.getTelefones(idpessoa));
	telefoneRepository.findAll().forEach(tl -> System.out.println("Telefone: "+tl.getNumero()+"\n Tipo: "+ tl.getTipo()+ "\n User: "+ tl.getPessoa().getNome()));	
		return modelAndView;
		
	}
	
	@GetMapping("/removertelefone/{idtelefone}")
	public ModelAndView excluirtelefone(@PathVariable("idtelefone") UUID idtelefone) {
		
		Pessoa pessoa = new Pessoa();
		if(idtelefone != null ) {
		pessoa =	telefoneRepository.findById(idtelefone).get().getPessoa();
		telefoneRepository.deleteById(idtelefone);
		}
	  ModelAndView modelAndView = new ModelAndView("./cadastro/telefones");
		
		 modelAndView.addObject("pessoaobj", pessoa);
		 modelAndView.addObject("telefones", telefoneRepository.getTelefones(pessoa.getId()));
		return modelAndView;
	}
	

	
	
}
