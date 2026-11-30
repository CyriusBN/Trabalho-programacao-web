package br.edu.fatec.devstart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.fatec.devstart.model.Inscricao;

public interface InscricaoRepository
	extends JpaRepository<Inscricao, Long> {
}
