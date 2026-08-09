package sn.gl.gestion_module_boot.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode(exclude = "classes")
@Entity
@Table(name = "modules")
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Le code module est obligatoire")
    @Column(unique = true)
    private String codeModule;

    @NotBlank(message = "Le libelle est obligatoire")
    private String libelle;

    @Positive(message = "Le coefficient doit etre positif")
    private double coefficient;

    @Positive(message = "Le volume horaire doit etre positif")
    private int volumeHoraire;

    @ManyToOne
    @JoinColumn(name = "prof_id")
    private Prof prof;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "module_classe",
            joinColumns = @JoinColumn(name = "module_id"),
            inverseJoinColumns = @JoinColumn(name = "classe_id")
    )
    private Set<Classe> classes = new HashSet<>();
}
