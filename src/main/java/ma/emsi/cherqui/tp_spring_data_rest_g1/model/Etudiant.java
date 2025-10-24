package ma.emsi.cherqui.tp_spring_data_rest_g1.model;

import jakarta.persistence.*;
import lombok.*;
import ma.emsi.cherqui.tp_spring_data_rest_g1.enums.Genre;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="etudiants")
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;
    @Column(name="nom_etudiant", nullable=false)
    String nom;
    @Column(name="prenom_etudiant")
    String prenom;
    @Enumerated(EnumType.STRING)
    Genre genre;
    @ManyToOne
    @JoinColumn(name = "id_centre")
    Centre centre;
}