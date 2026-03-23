package br.edu.uninassau.contatos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
@RequestMapping("/contatos")
public class ContatosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContatosApplication.class, args);
	}

	// POST - cadastrar contato
	@PostMapping
	public String cadastrarContato() {
		return "Contato cadastrado com sucesso!";
	}

	// GET - listar contatos
	@GetMapping
	public String listarContatos() {
		return "Contatos listados com sucesso!";
	}

	// PUT - atualizar contato
	@PutMapping
	public String atualizarContato() {
		return "Contato atualizado com sucesso!";
	}

	// DELETE - deletar contato
	@DeleteMapping
	public String deletarContato() {
		return "Contato deletado com sucesso!";
	}

}
