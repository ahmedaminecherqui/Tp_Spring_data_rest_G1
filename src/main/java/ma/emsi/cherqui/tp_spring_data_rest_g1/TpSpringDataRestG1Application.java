package ma.emsi.cherqui.tp_spring_data_rest_g1;

import ma.emsi.cherqui.tp_spring_data_rest_g1.enums.Genre;
import ma.emsi.cherqui.tp_spring_data_rest_g1.model.Centre;
import ma.emsi.cherqui.tp_spring_data_rest_g1.model.Etudiant;
import ma.emsi.cherqui.tp_spring_data_rest_g1.repositories.CentreRepository;
import ma.emsi.cherqui.tp_spring_data_rest_g1.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpSpringDataRestG1Application implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(TpSpringDataRestG1Application.class, args);
    }
    @Autowired
    EtudiantRepository etudiantRepository;

    @Autowired
    CentreRepository centreRepository;
    @Override
    public void run(String... args) throws Exception {
        Etudiant et1=Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et1);

        Etudiant et2=Etudiant.builder()
                .nom("Amine")
                .prenom("cherqui")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et2);

        Etudiant et3=Etudiant.builder()
                .nom("Chafiq")
                .prenom("hamza")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et3);

        Etudiant et4=Etudiant.builder()
                .nom("El Ouafi")
                .prenom("Yassmine")
                .genre(Genre.Femme)
                .build();
        etudiantRepository.save(et4);

        Centre c1=Centre.builder()
                .nom_centre("EMSI_Roudani")
                .adresse("Roudani")
                .build();
        centreRepository.save(c1);

        Centre c2=Centre.builder()
                .nom_centre("EMSI_Maarif")
                .adresse("Maarif")
                .build();
        centreRepository.save(c2);

        Centre c3=Centre.builder()
                .nom_centre("EMSI_CFC")
                .adresse("CFC")
                .build();
        centreRepository.save(c3);

    }
}
