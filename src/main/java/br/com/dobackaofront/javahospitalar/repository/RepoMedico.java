package br.com.dobackaofront.javahospitalar.repository;

import br.com.dobackaofront.javahospitalar.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoMedico extends JpaRepository<Medico,Integer> {
}
