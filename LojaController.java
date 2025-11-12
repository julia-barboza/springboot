package com.example.Loja.Controller;

	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RestController;

	@RestController
	public class LojaController {

	    @GetMapping("compras")
	    public String mostrarCompras() {
	        return "você acessou o setor de compras!";
	    }

	    @GetMapping("vendas")
	    public String mostrarVendas() {
	        return "você acessou o setor de vendas!";
	    }

	    @GetMapping("estoque")
	    public String mostrarEstoque() {
	        return "você acessou o setor de estoque!";
	    }
	}

