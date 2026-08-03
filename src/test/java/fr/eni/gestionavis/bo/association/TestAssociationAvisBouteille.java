package fr.eni.gestionavis.bo.association;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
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

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestAssociationAvisBouteille {

    @Autowired
    AvisRepository avisRepository;

    @Autowired
    BouteilleRepository bouteilleRepository;

    @Test
    public void test_save_avis_bouteille(){
        final List<Bouteille> listeBouteilles = bouteilleRepository.findAll();
        assertThat(listeBouteilles).isNotNull();
        assertThat(listeBouteilles).isNotEmpty();

        final Bouteille bouteilleDB = listeBouteilles.getFirst();

        final Avis avis = Avis.builder()
                .note(3)
                .commentaire("de la pisse d'ane")
                .date(LocalDateTime.now())
                .client(Client.builder()
                        .pseudo("gerard@gmail.com")
                        .quantiteCommandee(9)
                        .build())
                .build();

        avis.setBouteille(bouteilleDB);

        final Avis avisDB = avisRepository.save(avis);
        assertThat(avisDB.getId()).isNotNull();
        assertThat(avisDB.getId()).isNotBlank();

        assertThat(avisDB.getBouteille()).isNotNull();
        assertThat(avisDB.getBouteille()).isEqualTo(bouteilleDB);

        log.info(avisDB.toString());
    }
}
