package fr.eni.gestionavis.bo.clefcomposite;

import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.BouteilleId;
import fr.eni.gestionavis.dal.BouteilleRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@SpringBootTest
public class TestBouteilleDocument {

    @Autowired
    BouteilleRepository bouteilleRepository;

    @Test
    public  void test_save_bouteille(){
        BouteilleId bouteilleId = BouteilleId.builder()
                .idBouteille(12)
                .idRegion(5)
                .idCouleur(8)
                .build();

        Bouteille bouteille = Bouteille.builder()
                .id(bouteilleId)
                .nom("vinasse")
                .build();

        bouteilleRepository.save(bouteille);

        Optional<Bouteille> opt = bouteilleRepository.findById(bouteilleId);
        assertThat(opt).isNotNull();
        assertThat(opt.isPresent()).isTrue();

        Bouteille bouteilleDB = opt.get();
        assertThat(bouteilleDB).isNotNull();
        assertThat(bouteilleDB.getNom()).isNotNull();
        assertThat(bouteilleDB.getNom()).isEqualTo("vinasse");

        log.info(bouteilleDB.toString());
    }
}
