package sn.gl.gestion_module_boot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.gl.gestion_module_boot.entity.Classe;
import sn.gl.gestion_module_boot.service.ClasseService;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
public class ClasseController {

    private final ClasseService classeService;

    @GetMapping
    public List<Classe> getAll() {
        return classeService.findAll();
    }

    @GetMapping("/{id}")
    public Classe getById(@PathVariable("id") int id) {
        return classeService.findById(id);
    }

    @GetMapping("/{id}/volume-horaire")
    public double volumeHoraire(@PathVariable("id") int id) {
        return classeService.calculerVolumeHoraireTotal(id);
    }

    @PostMapping
    public ResponseEntity<Classe> create(@Valid @RequestBody Classe classe) {
        Classe saved = classeService.save(classe);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Classe update(@PathVariable("id") int id, @Valid @RequestBody Classe classe) {
        return classeService.update(id, classe);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        classeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
