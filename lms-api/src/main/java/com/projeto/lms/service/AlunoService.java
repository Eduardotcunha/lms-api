package com.projeto.lms.service;

import com.projeto.lms.dto.AlunoRelatorioDTO;
import com.projeto.lms.model.Aluno;
import com.projeto.lms.model.Matricula;
import com.projeto.lms.repository.AlunoRepository;
import com.projeto.lms.repository.MatriculaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private MatriculaRepository matriculaRepository;

    // Métodos CRUD básicos para Aluno (não mostrados, mas necessários)

    /**
     * Operação Adicional 4: Resposta agregada ou combinada.
     * Gera um relatório consolidado do desempenho de um aluno em todos os cursos.
     */
    public List<AlunoRelatorioDTO> gerarRelatorioGeral(Long alunoId) {

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado."));

        // Busca todas as matrículas do aluno (simulação)
        List<Matricula> todasMatriculas = matriculaRepository.findAll();

        // Filtra e Mapeia a resposta combinada para o DTO
        return todasMatriculas.stream()
                // Acesso via getAluno().getId() corrigido pelos getters manuais
                .filter(m -> m.getAluno().getId().equals(alunoId))
                .map(m -> {
                    // Acesso via getCertificado() corrigido pelo getter manual
                    boolean certificadoEmitido = m.getCertificado() != null;

                    String status = "Em Andamento";
                    if (certificadoEmitido) {
                        status = "Concluído e Certificado";
                    } else if (m.getProgresso() >= 100.0) { // Acesso via getProgresso()
                        status = "Aguardando Emissão";
                    }

                    return new AlunoRelatorioDTO(
                            aluno.getId(),           // Long
                            aluno.getNome(),         // String
                            m.getCurso().getTitulo(),// String
                            m.getProgresso(),        // Double (Acesso via getter manual)
                            certificadoEmitido,      // Boolean
                            status                   // String
                    );
                })
                .collect(Collectors.toList());
    }
}