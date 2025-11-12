package com.example.Gerenciador.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

	@GetMapping("users")
	public String mostrarUsers() {
		return "você acessou os usuários";
	}

	@GetMapping("funcionários")
	public String mostrarFuncionarios() {
		return "você acessou os funcionários";
	}

	@GetMapping("visitantes")
	public String mostrarVisitantes() {
		return "você acessou os visitantes";
	}

	@GetMapping("admin")
	public String mostrarAdmin() {
		return "você acessou os administradores";
	}
}
