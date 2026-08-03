package fr.eni.gestionavis.bo.vin;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
@Builder
public class BouteilleId implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Field(name = "bottle_id")
    private int idBouteille;

    @Field(name = "region_id")
    private int idRegion;

    @Field(name = "color_id")
    private int idCouleur;

}
