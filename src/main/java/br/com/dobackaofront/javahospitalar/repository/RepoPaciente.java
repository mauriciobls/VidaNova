package br.com.dobackaofront.javahospitalar.repository;

import br.com.dobackaofront.javahospitalar.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoPaciente extends JpaRepository<Paciente,Integer> {
}
