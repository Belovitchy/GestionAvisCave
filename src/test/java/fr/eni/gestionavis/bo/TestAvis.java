package fr.eni.gestionavis.bo;

import fr.eni.gestionavis.dal.AvisRepository;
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
public class TestAvis {

    @Autowired
    AvisRepository avisRepository;

    @Test
    public void test_saveAvis(){
        Avis avis = Avis.builder()
                .note(4)
                .commentaire("trop sucré")
                .date(LocalDateTime.now())
                .build();
        Avis avisDB = avisRepository.save(avis);
        assertThat(avisDB.getId()).isNotNull();
        assertThat(avisDB.getId()).isNotBlank();

        log.info(avisDB.toString());
    }

    @Test
    public void test_findAll_avis(){
        List<Avis> listeAvis = avisRepository.findAll();
        assertThat(listeAvis).isNotNull();
        assertThat(listeAvis).isNotEmpty();
        //assertThat(listeAvis.size()).isEqualTo(1);
        log.info(listeAvis.toString());
    }
}
