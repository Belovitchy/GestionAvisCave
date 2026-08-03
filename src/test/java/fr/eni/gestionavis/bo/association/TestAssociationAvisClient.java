package fr.eni.gestionavis.bo.association;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
import fr.eni.gestionavis.dal.AvisRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestAssociationAvisClient {

    @Autowired
    AvisRepository avisRepository;

    @Test
    public void test_save_avis_client(){
        final Client client = Client.builder()
                .pseudo("loloGeo@email.com")
                .quantiteCommandee(2)
                .build();

        final Avis avis = Avis.builder()
                .note(4)
                .commentaire("gout de chiote")
                .date(LocalDateTime.now())
                .build();
        //association
        avis.setClient(client);

        final Avis avisDB = avisRepository.save(avis);
        assertThat(avisDB.getId()).isNotNull();
        assertThat(avisDB.getId()).isNotBlank();

        final Client clientDB = avisDB.getClient();
        assertThat(clientDB).isNotNull();
        assertThat(clientDB).isEqualTo(client);

        log.info(avisDB.toString());
    }
}
