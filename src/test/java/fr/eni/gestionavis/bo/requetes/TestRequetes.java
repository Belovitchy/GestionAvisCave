package fr.eni.gestionavis.bo.requetes;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.dal.AvisRepository;
import fr.eni.gestionavis.dal.BouteilleRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestRequetes {

    @Autowired
    AvisRepository avisRepository;

    @Autowired
    BouteilleRepository bouteilleRepository;

    @Test
    public void test_findByNoteLessThan_3(){
        List<Avis> listeAvis = avisRepository.findByNoteLessThan(3);
        assertThat(listeAvis).isNotNull();
        assertThat(listeAvis).isNotEmpty();
        assertThat(listeAvis.size()).isGreaterThan(1);
        log.info("nbr notes < 3 : "+listeAvis.size());
        log.info(listeAvis.toString());
    }

    @Test
    public void test_findByNoteGreaterThan_3(){
        List<Avis> listeAvis = avisRepository.findByNoteGreaterThan(2);
        assertThat(listeAvis).isNotNull();
        assertThat(listeAvis).isNotEmpty();
        assertThat(listeAvis.size()).isGreaterThan(1);
        log.info("nbr notes >= 3 : "+listeAvis.size());
        log.info(listeAvis.toString());
    }

    @Test
    public void test_findByBouteille(){
        Bouteille bout = Bouteille.builder()
                .idBouteille(1999).idRegion(2).idCouleur(3).build();
        final Optional<Bouteille> opt = bouteilleRepository.findById(bout.getIdBouteille());
        assertThat(opt).isPresent();
        Bouteille bouteilleDB =opt.get();

        List<Avis> avisBouteille = avisRepository.findByBouteille(bouteilleDB);
        assertThat(avisBouteille).isNotNull();
        assertThat(avisBouteille).isNotEmpty();
        assertThat(avisBouteille.size()).isGreaterThan(1);
        log.info("nbr avis pour la bouteille (" + bouteilleDB.toString()+"): "+avisBouteille.size());
        log.info((avisBouteille.toString()));
    }

    @Test
    public void test_findByBouteilleIdBouteille(){
        Bouteille bout = Bouteille.builder()
                .idBouteille(1999).idRegion(2).idCouleur(3).build();
        final Optional<Bouteille> opt = bouteilleRepository.findById(bout.getIdBouteille());
        assertThat(opt).isPresent();
        Bouteille bouteilleDB =opt.get();
        log.info(bouteilleDB.toString());

        List<Avis> avisBouteille = avisRepository.findByBouteilleIdBouteille(bouteilleDB.getIdBouteille());
        assertThat(avisBouteille).isNotNull();
        log.info("nbr avis pour la bouteille (" + bouteilleDB.toString()+"): "+avisBouteille.size());
        assertThat(avisBouteille).isNotEmpty();
        assertThat(avisBouteille.size()).isGreaterThan(1);
        log.info("nbr avis pour la bouteille (" + bouteilleDB.toString()+"): "+avisBouteille.size());
        log.info((avisBouteille.toString()));
    }

    @Test
    public void test_findByClientPseudo_patricketoile(){
        String pseudo = "patricketoile@email.fr";
        final List<Avis> avisPatrick = avisRepository.findByClientPseudo(pseudo);
        assertThat(avisPatrick).isNotNull();
        assertThat(avisPatrick).isNotEmpty();
        assertThat(avisPatrick.size()).isGreaterThan(1);
        log.info("nbr avis de Patrick : "+avisPatrick.size());
        log.info(avisPatrick.toString());

    }

    @Test
    public void findByClientQuantiteCommandeeGreaterThan_100(){
        int qte = 100;
        List<Avis> listeAvis = avisRepository.findByClientQuantiteCommandeeGreaterThan(qte);
        assertThat(listeAvis).isNotNull();
        assertThat(listeAvis).isNotEmpty();
        assertThat(listeAvis.size()).isGreaterThan(1);
        log.info("nbr avis avec qte > 100 : "+listeAvis.size());
        log.info(listeAvis.toString());
    }

    @Test
    public void test_findByDateBetween(){
        LocalDateTime debut = LocalDateTime.of(2023, 7, 13, 12, 28);
        LocalDateTime fin = LocalDateTime.of(2023, 7, 31, 15, 28);
        List<Avis> listeAvis = avisRepository.findByDateBetween(debut,fin);
        assertThat(listeAvis).isNotNull();
        assertThat(listeAvis).isNotEmpty();
        assertThat(listeAvis.size()).isEqualTo(6);
        log.info(listeAvis.toString());
    }
}
