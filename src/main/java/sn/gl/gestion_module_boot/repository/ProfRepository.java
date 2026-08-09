package sn.gl.gestion_module_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.gl.gestion_module_boot.entity.Prof;

import java.util.List;

public interface ProfRepository extends JpaRepository<Prof, Integer> {

    // Requete derivee (methode findByXxx) - exigence explicite du sujet
    List<Prof> findByNomContainingIgnoreCase(String nom);
}
