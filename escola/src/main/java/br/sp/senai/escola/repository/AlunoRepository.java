package br.sp.senai.escola.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.sp.senai.escola.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

	

}
