package sn.gl.gestion_module_boot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.gl.gestion_module_boot.entity.Classe;
import sn.gl.gestion_module_boot.entity.Module;
import sn.gl.gestion_module_boot.entity.Prof;
import sn.gl.gestion_module_boot.exception.EffectifMaxAtteintException;
import sn.gl.gestion_module_boot.exception.ResourceNotFoundException;
import sn.gl.gestion_module_boot.repository.ClasseRepository;
import sn.gl.gestion_module_boot.repository.ModuleRepository;
import sn.gl.gestion_module_boot.repository.ProfRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ModuleService {

    private static final int MAX_MODULES_PAR_CLASSE = 10;

    private final ModuleRepository moduleRepository;
    private final ProfRepository profRepository;
    private final ClasseRepository classeRepository;

    public List<Module> findAll() {
        return moduleRepository.findAll();
    }

    public Module findById(int id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module introuvable, id=" + id));
    }

    @Transactional
    public Module save(Module module) {
        resoudreRelations(module);
        return moduleRepository.save(module);
    }

    @Transactional
    public Module update(int id, Module module) {
        Module existant = findById(id);
        existant.setCodeModule(module.getCodeModule());
        existant.setLibelle(module.getLibelle());
        existant.setCoefficient(module.getCoefficient());
        existant.setVolumeHoraire(module.getVolumeHoraire());
        existant.setProf(module.getProf());
        existant.setClasses(module.getClasses());
        resoudreRelations(existant);
        return moduleRepository.save(existant);
    }

    @Transactional
    public void delete(int id) {
        if (!moduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Module introuvable, id=" + id);
        }
        moduleRepository.deleteById(id);
    }

    // Recharge les entites Prof/Classe depuis leur id (evite d'ecraser des donnees
    // avec des objets partiellement remplis envoyes par le client JSON), et applique
    // la regle metier du quota par classe.
    private void resoudreRelations(Module module) {
        if (module.getProf() != null && module.getProf().getId() != 0) {
            Prof prof = profRepository.findById(module.getProf().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Prof introuvable, id=" + module.getProf().getId()));
            module.setProf(prof);
        } else {
            module.setProf(null);
        }

        if (module.getClasses() != null && !module.getClasses().isEmpty()) {
            Set<Classe> resolues = new HashSet<>();
            for (Classe c : module.getClasses()) {
                Classe classe = classeRepository.findById(c.getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Classe introuvable, id=" + c.getId()));
                resolues.add(classe);
            }
            for (Classe classe : resolues) {
                List<Module> modulesDeLaClasse = moduleRepository.findByClasseId(classe.getId());
                boolean dejaAffecte = modulesDeLaClasse.stream().anyMatch(m -> m.getId() == module.getId());
                if (!dejaAffecte && modulesDeLaClasse.size() >= MAX_MODULES_PAR_CLASSE) {
                    throw new EffectifMaxAtteintException(
                            "La classe '" + classe.getLibelle() + "' a deja atteint le maximum de "
                                    + MAX_MODULES_PAR_CLASSE + " modules.");
                }
            }
            module.setClasses(resolues);
        }
    }
}
