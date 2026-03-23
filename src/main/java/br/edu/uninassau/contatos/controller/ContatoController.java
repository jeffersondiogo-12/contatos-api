package br.edu.uninassau.contatos.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

	@PostMapping
	public String criarContato() {
		return "Contato criado com sucesso!";
	}

	@GetMapping
	public String listarContatos() {
		return "Contatos listados com sucesso!";
	}

	@PutMapping
	public String atualizarContato() {
		return "Contato atualizado com sucesso!";
	}

	@DeleteMapping
	public String deletarContato() {
		return "Contato deletado com sucesso!";
	}

}
