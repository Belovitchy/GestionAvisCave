package fr.eni.gestionavis.dal;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.vin.Bouteille;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@RepositoryRestResource(collectionResourceRel = "avis", path = "avis")
public interface AvisRepository extends MongoRepository<Avis, String> {

    List<Avis> findByNoteLessThan(@Param("note") int note);

    List<Avis> findByNoteGreaterThan(@Param("note") int note);

    List<Avis> findByBouteille(@Param("bouteille")Bouteille bouteille);
    List<Avis> findByBouteilleIdBouteille(@Param("idBouteille")Integer idBouteille);

    List<Avis> findByClientPseudo(@Param("pseudo") String pseudo);

    List<Avis> findByClientQuantiteCommandeeGreaterThan(@Param("qte") int qte);

    List<Avis> findByDateBetween(
            @Param("deb") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime deb,
            @Param("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin);
}
