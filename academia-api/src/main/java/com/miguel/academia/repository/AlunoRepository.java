package com.miguel.academia.repository;
import com.miguel.academia.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    List<Aluno> findByStatus(Aluno.StatusAluno status);
    List<Aluno> findByPlanoId(Long planoId);
    boolean existsByEmail(String email);
}
