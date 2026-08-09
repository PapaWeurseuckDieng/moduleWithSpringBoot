package sn.gl.gestion_module_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.gl.gestion_module_boot.entity.Module;

import java.util.List;

public interface ModuleRepository extends JpaRepository<Module, Integer> {

    // Requete personnalisee @Query - exigence explicite du sujet
    @Query("SELECT m FROM Module m JOIN m.classes c WHERE c.id = :classeId")
    List<Module> findByClasseId(@Param("classeId") int classeId);
}
