package sn.gl.gestion_module_boot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.gl.gestion_module_boot.entity.Prof;
import sn.gl.gestion_module_boot.service.ProfService;

import java.util.List;

@RestController
@RequestMapping("/api/profs")
@RequiredArgsConstructor
public class ProfController {

    private final ProfService profService;

    @GetMapping
    public List<Prof> getAll() {
        return profService.findAll();
    }

    @GetMapping("/{id}")
    public Prof getById(@PathVariable("id") int id) {
        return profService.findById(id);
    }

    @GetMapping("/{id}/nb-modules")
    public int nbModules(@PathVariable("id") int id) {
        return profService.countModulesEnseignes(id);
    }

    @PostMapping
    public ResponseEntity<Prof> create(@Valid @RequestBody Prof prof) {
        Prof saved = profService.save(prof);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Prof update(@PathVariable("id") int id, @Valid @RequestBody Prof prof) {
        return profService.update(id, prof);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        profService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
