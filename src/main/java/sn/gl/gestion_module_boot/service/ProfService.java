package sn.gl.gestion_module_boot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.gl.gestion_module_boot.entity.Prof;
import sn.gl.gestion_module_boot.exception.ResourceNotFoundException;
import sn.gl.gestion_module_boot.repository.ProfRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfService {

    private final ProfRepository profRepository;

    public List<Prof> findAll() {
        return profRepository.findAll();
    }

    public Prof findById(int id) {
        return profRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prof introuvable, id=" + id));
    }

    @Transactional
    public Prof save(Prof prof) {
        return profRepository.save(prof);
    }

    @Transactional
    public Prof update(int id, Prof prof) {
        Prof existant = findById(id);
        existant.setMatricule(prof.getMatricule());
        existant.setNom(prof.getNom());
        existant.setPrenom(prof.getPrenom());
        existant.setTelephone(prof.getTelephone());
        return profRepository.save(existant);
    }

    @Transactional
    public void delete(int id) {
        if (!profRepository.existsById(id)) {
            throw new ResourceNotFoundException("Prof introuvable, id=" + id);
        }
        profRepository.deleteById(id);
    }

    // Methode metier non triviale
    public int countModulesEnseignes(int profId) {
        return findById(profId).getModules().size();
    }
}
