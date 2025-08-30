package br.sp.senai.escola.model;

import br.sp.senai.escola.model.enumerador.Estatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


	@Entity
	@Table(name="alunos")
	public class Aluno {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		Long ID;
		@Column(length =120)
		String NOME;
		@Column(nullable = false, unique = true)
		String cpf;
		@Column(nullable = false, unique = true)
		String email;
		@Column(nullable = false)
		@Enumerated(EnumType.ORDINAL)
		private Estatus status;
		
		@ManyToOne
		@JoinColumn(name="turma_id", referencedColumnName = "id" )
		private Turma turma;
		
		public Aluno() {}
		
		
		
		public Aluno(Long iD, String nOME, String cpf, String email, Estatus status, Turma turma) {
			super();
			ID = iD;
			NOME = nOME;
			this.cpf = cpf;
			this.email = email;
			this.status = status;
			this.turma = turma;
		}



		public Long getID() {
			return ID;
		}
		public void setID(Long iD) {
			ID = iD;
		}
		public String getNOME() {
			return NOME;
		}
		public void setNOME(String nOME) {
			NOME = nOME;
		}
		public String getCpf() {
			return cpf;
		}
		public void setCpf(String cpf) {
			this.cpf = cpf;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public Estatus getStatus() {
			return status;
		}
		public void setStatus(Estatus status) {
			this.status = status;
		}
		public Turma getTurma() {
			return turma;
		}
		public void setTurma(Turma turma) {
			this.turma = turma;
		}
		
		
		
	}


