package sn.gl.gestion_module_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.gl.gestion_module_boot.entity.Classe;

import java.util.Optional;

public interface ClasseRepository extends JpaRepository<Classe, Integer> {

    Optional<Classe> findByCodeClasse(String codeClasse);
}
