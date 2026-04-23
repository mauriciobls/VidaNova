package br.com.dobackaofront.javahospitalar.repository;

import br.com.dobackaofront.javahospitalar.model.Atendimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoAtendimento extends JpaRepository<Atendimento, Integer> {
}
