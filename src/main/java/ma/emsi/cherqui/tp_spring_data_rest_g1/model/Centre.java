package ma.emsi.cherqui.tp_spring_data_rest_g1.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "centres")
public class Centre {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;
    String nom_centre;
    String adresse;
    @OneToMany(mappedBy = "centre")
    List<Etudiant> etudiants;
}
