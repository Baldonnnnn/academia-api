package com.miguel.academia.controller;

import com.miguel.academia.dto.AlunoDTO;
import com.miguel.academia.model.Aluno;
import com.miguel.academia.model.Plano;
import com.miguel.academia.service.AcademiaService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/academia")
public class AcademiaController {

    private final AcademiaService academiaService;

    public AcademiaController(AcademiaService academiaService) {
        this.academiaService = academiaService;
    }

    @GetMapping("/alunos")
    public ResponseEntity<List<AlunoDTO>> listar(
            @RequestParam(required = false) Aluno.StatusAluno status) {
        return ResponseEntity.ok(academiaService.listar(status));
    }

    @GetMapping("/alunos/{id}")
    public ResponseEntity<AlunoDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(academiaService.buscarPorId(id));
    }

    @PostMapping("/alunos/{planoId}")
    public ResponseEntity<AlunoDTO> matricular(@RequestBody AlunoDTO dto, @PathVariable Long planoId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(academiaService.matricular(dto, planoId));
    }

    @PatchMapping("/alunos/{id}/renovar/{planoId}")
    public ResponseEntity<AlunoDTO> renovar(@PathVariable Long id, @PathVariable Long planoId) {
        return ResponseEntity.ok(academiaService.renovar(id, planoId));
    }

    @PatchMapping("/alunos/{id}/status")
    public ResponseEntity<AlunoDTO> atualizarStatus(@PathVariable Long id,
                                                     @RequestBody Map<String, String> body) {
        Aluno.StatusAluno status = Aluno.StatusAluno.valueOf(body.get("status"));
        return ResponseEntity.ok(academiaService.atualizarStatus(id, status));
    }

    @GetMapping("/planos")
    public ResponseEntity<List<Plano>> listarPlanos() {
        return ResponseEntity.ok(academiaService.listarPlanos());
    }
}
