package ma.emsi.cherqui.tp_spring_data_rest_g1.repositories;

import ma.emsi.cherqui.tp_spring_data_rest_g1.model.Centre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface CentreRepository extends JpaRepository<Centre,Long> {
}
