package sn.gl.gestion_module_boot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.gl.gestion_module_boot.entity.Classe;
import sn.gl.gestion_module_boot.entity.Module;
import sn.gl.gestion_module_boot.exception.ResourceNotFoundException;
import sn.gl.gestion_module_boot.repository.ClasseRepository;
import sn.gl.gestion_module_boot.repository.ModuleRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClasseService {

    private final ClasseRepository classeRepository;
    private final ModuleRepository moduleRepository;

    public List<Classe> findAll() {
        return classeRepository.findAll();
    }

    public Classe findById(int id) {
        return classeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classe introuvable, id=" + id));
    }

    @Transactional
    public Classe save(Classe classe) {
        return classeRepository.save(classe);
    }

    @Transactional
    public Classe update(int id, Classe classe) {
        Classe existante = findById(id);
        existante.setCodeClasse(classe.getCodeClasse());
        existante.setLibelle(classe.getLibelle());
        return classeRepository.save(existante);
    }

    @Transactional
    public void delete(int id) {
        if (!classeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Classe introuvable, id=" + id);
        }
        classeRepository.deleteById(id);
    }

    // Methode metier non triviale : volume horaire total pondere
    public double calculerVolumeHoraireTotal(int classeId) {
        List<Module> modules = moduleRepository.findByClasseId(classeId);
        double total = 0;
        for (Module m : modules) {
            total += m.getVolumeHoraire();
        }
        return total;
    }
}
