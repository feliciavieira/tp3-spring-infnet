package br.edu.infnet.tp3.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "mv_painel_tatico_missao", schema = "operacoes")
public class MissaoPainel {

    @Id
    private Long missao_id;

    private String titulo;
    private String status;
    private Integer nivel_perigo;
    private Long organizacao_id;
    private Integer total_participantes;
    private Double nivel_medio_equipe;
    private Double total_recompensa;
    private Integer total_mvps;
    private Integer participantes_com_companheiro;
    private LocalDateTime ultima_atualizacao;
    private Double indice_prontidao;
}