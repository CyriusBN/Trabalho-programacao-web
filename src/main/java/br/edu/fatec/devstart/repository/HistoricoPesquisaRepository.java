package br.edu.fatec.devstart.repository;

import br.edu.fatec.devstart.model.HistoricoPesquisa;
import br.edu.fatec.devstart.model.Inscricao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoPesquisaRepository extends JpaRepository<HistoricoPesquisa, Long> {

    List<HistoricoPesquisa> findTop10ByOrderByDataHoraDesc();

    @Query("""
           SELECT i FROM Inscricao i
           WHERE LOWER(i.nome) LIKE LOWER(CONCAT('%', :termo, '%'))
              OR LOWER(i.email) LIKE LOWER(CONCAT('%', :termo, '%'))
              OR LOWER(i.nivel) LIKE LOWER(CONCAT('%', :termo, '%'))
              OR (i.telefone IS NOT NULL AND i.telefone LIKE CONCAT('%', :termo, '%'))
           ORDER BY i.nome ASC
           """)
    List<Inscricao> buscarInscricoes(@Param("termo") String termo);
}