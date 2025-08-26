package com.rafael.orientacaoAObjetos;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import com.estudo.rafael.entity.Pessoa;

public class CadastroDePessoa {

	ArrayList<Pessoa> pessoaList = new ArrayList<>();

	Maternidade maternidade = new Maternidade();

	public static void main(String[] args) throws ParseException {
		new CadastroDePessoa().rodar();
	}

	private void rodar() throws ParseException {
		Pessoa zumba = maternidade.nascer("Zumba Games", "masculino");
		Pessoa zefrina = maternidade.nascer("Zefrina Silva", "feminino");
		Pessoa joao = maternidade.nascer("Joao Silva", "masculino");
		Pessoa robo = maternidade.nascer("Robo Android", "robo");
		
		pessoaList.add(zumba);
		pessoaList.add(zefrina);
		pessoaList.add(joao);
		pessoaList.add(robo);
		
		ArrayList<Pessoa> homemList = new ArrayList<>();
		ArrayList<Pessoa> mulherList = new ArrayList<>();
		ArrayList<Pessoa> outrosGeneros = new ArrayList<>();
		
		
		for(Pessoa pessoa : pessoaList) {
			if(pessoa.getSexo().equals("masculino")) {
				homemList.add(pessoa);
			} else if(pessoa.getSexo().equals("feminino")) {
				mulherList.add(pessoa);
			} else {
				outrosGeneros.add(pessoa);
			}
		}
		
		System.out.println("");
	}
}
