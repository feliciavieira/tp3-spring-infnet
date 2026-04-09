package br.edu.infnet.tp3.repository;

import br.edu.infnet.tp3.model.MissaoPainel;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface MissaoRepository extends JpaRepository<MissaoPainel, Long> {
    // Essa linha faz a busca dos últimos 15 dias ordenada por prontidão
    List<MissaoPainel> findByUltimaAtualizacaoAfterOrderByIndiceProntidaoDesc(LocalDateTime data, Pageable pageable);
}