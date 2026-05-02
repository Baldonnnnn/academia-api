package com.miguel.academia.service;

import com.miguel.academia.dto.AlunoDTO;
import com.miguel.academia.exception.*;
import com.miguel.academia.model.*;
import com.miguel.academia.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AcademiaService {

    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;

    public AcademiaService(AlunoRepository alunoRepository, PlanoRepository planoRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
    }

    public List<AlunoDTO> listar(Aluno.StatusAluno status) {
        if (status != null) return alunoRepository.findByStatus(status).stream().map(AlunoDTO::new).collect(Collectors.toList());
        return alunoRepository.findAll().stream().map(AlunoDTO::new).collect(Collectors.toList());
    }

    public AlunoDTO buscarPorId(Long id) {
        return new AlunoDTO(findById(id));
    }

    @Transactional
    public AlunoDTO matricular(AlunoDTO dto, Long planoId) {
        if (alunoRepository.existsByEmail(dto.getEmail()))
            throw new BusinessException("E-mail já cadastrado: " + dto.getEmail());
        Plano plano = planoRepository.findById(planoId)
                .orElseThrow(() -> new ResourceNotFoundException("Plano não encontrado com id: " + planoId));
        Aluno aluno = new Aluno(dto.getNome(), dto.getEmail(), dto.getTelefone(), dto.getDataNascimento(), plano);
        return new AlunoDTO(alunoRepository.save(aluno));
    }

    @Transactional
    public AlunoDTO renovar(Long id, Long planoId) {
        Aluno aluno = findById(id);
        Plano plano = planoRepository.findById(planoId)
                .orElseThrow(() -> new ResourceNotFoundException("Plano não encontrado com id: " + planoId));
        aluno.setPlano(plano);
        aluno.setDataVencimento(LocalDate.now().plusMonths(plano.getDuracaoMeses()));
        aluno.setStatus(Aluno.StatusAluno.ATIVO);
        return new AlunoDTO(alunoRepository.save(aluno));
    }

    @Transactional
    public AlunoDTO atualizarStatus(Long id, Aluno.StatusAluno novoStatus) {
        Aluno aluno = findById(id);
        aluno.setStatus(novoStatus);
        return new AlunoDTO(alunoRepository.save(aluno));
    }

    public List<com.miguel.academia.model.Plano> listarPlanos() {
        return planoRepository.findAll();
    }

    private Aluno findById(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com id: " + id));
    }
}
