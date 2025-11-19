package com.projeto.lms.model;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
// @AllArgsConstructor (Recomendado remover se o construtor manual for usado)
public class MatriculaId implements Serializable {

    // 1. Atributos devem vir primeiro
    private Long alunoId;
    private Long cursoId;

    // 2. Construtor manual (para resolver o erro)
    public MatriculaId(Long alunoId, Long cursoId) {
        this.alunoId = alunoId;
        this.cursoId = cursoId;
    }
}