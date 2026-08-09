package sn.gl.gestion_module_boot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.gl.gestion_module_boot.entity.Module;
import sn.gl.gestion_module_boot.service.ModuleService;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final ModuleService moduleService;

    @GetMapping
    public List<Module> getAll() {
        return moduleService.findAll();
    }

    @GetMapping("/{id}")
    public Module getById(@PathVariable("id") int id) {
        return moduleService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Module> create(@Valid @RequestBody Module module) {
        Module saved = moduleService.save(module);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Module update(@PathVariable("id") int id, @Valid @RequestBody Module module) {
        return moduleService.update(id, module);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        moduleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
