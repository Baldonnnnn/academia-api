package com.miguel.academia.repository;
import com.miguel.academia.model.Plano;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface PlanoRepository extends JpaRepository<Plano, Long> {}
