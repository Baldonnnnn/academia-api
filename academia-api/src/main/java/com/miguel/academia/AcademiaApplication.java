package com.miguel.academia;

import com.miguel.academia.model.*;
import com.miguel.academia.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class AcademiaApplication {
    public static void main(String[] args) {
        SpringApplication.run(AcademiaApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(AlunoRepository alunoRepo, PlanoRepository planoRepo) {
        return args -> {
            Plano basic = planoRepo.save(new Plano("Basic", new BigDecimal("79.90"), 1, "Acesso livre às máquinas"));
            Plano premium = planoRepo.save(new Plano("Premium", new BigDecimal("129.90"), 1, "Máquinas + aulas coletivas"));
            Plano vip = planoRepo.save(new Plano("VIP", new BigDecimal("199.90"), 1, "Tudo + personal trainer"));

            alunoRepo.save(new Aluno("Miguel Baldon", "miguel@email.com", "(11)99999-1111", LocalDate.of(2005, 4, 15), premium));
            alunoRepo.save(new Aluno("João Silva", "joao@email.com", "(11)98888-2222", LocalDate.of(1995, 6, 20), basic));
            alunoRepo.save(new Aluno("Maria Santos", "maria@email.com", "(11)97777-3333", LocalDate.of(1990, 3, 10), vip));
        };
    }
}
