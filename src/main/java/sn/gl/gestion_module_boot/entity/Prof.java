package sn.gl.gestion_module_boot.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(exclude = "modules")
@Entity
@Table(name = "profs")
public class Prof {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Le matricule est obligatoire")
    @Column(unique = true)
    private String matricule;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    private String prenom;

    private String telephone;

    // Cachee du JSON : evite la boucle infinie Prof -> modules -> module.prof -> Prof...
    @JsonIgnore
    @OneToMany(mappedBy = "prof", fetch = FetchType.LAZY)
    private List<Module> modules = new ArrayList<>();
}
