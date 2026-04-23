package br.com.dobackaofront.javahospitalar.repository;

import br.com.dobackaofront.javahospitalar.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoEndereco extends JpaRepository<Endereco,Integer> {
}
