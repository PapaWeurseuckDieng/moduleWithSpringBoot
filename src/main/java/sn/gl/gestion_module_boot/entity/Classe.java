package sn.gl.gestion_module_boot.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode(exclude = "modules")
@Entity
@Table(name = "classes")
public class Classe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Le code classe est obligatoire")
    @Column(unique = true)
    private String codeClasse;

    @NotBlank(message = "Le libelle est obligatoire")
    private String libelle;

    @JsonIgnore
    @ManyToMany(mappedBy = "classes", fetch = FetchType.LAZY)
    private Set<Module> modules = new HashSet<>();
}
