package com.rafael.orientacaoAObjetos;

import java.util.Date;

import com.estudo.rafael.entity.Pessoa;

public class Maternidade {
	public Pessoa nascer(String nome, String sexo) {
		Pessoa pessoa = new Pessoa();
		pessoa.setNome(nome);
		pessoa.setSexo(sexo);
		pessoa.setDataDeNascimento(new Date());
		return pessoa;
	}
}
