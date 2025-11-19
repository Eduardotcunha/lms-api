package com.projeto.lms.controller;

import com.projeto.lms.dto.AlunoRelatorioDTO;
import com.projeto.lms.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    // ... Implemente os métodos CRUD básicos para Aluno (POST, GET, DELETE) ...

    // Operação Adicional 4: Resposta Agregada/Combinada
    // Exemplo de URL: GET /api/alunos/1/relatorio
    @GetMapping("/{alunoId}/relatorio")
    public ResponseEntity<List<AlunoRelatorioDTO>> gerarRelatorioGeral(@PathVariable Long alunoId) {
        try {
            List<AlunoRelatorioDTO> relatorio = alunoService.gerarRelatorioGeral(alunoId);
            return ResponseEntity.ok(relatorio);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}