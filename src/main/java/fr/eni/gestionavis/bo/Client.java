package fr.eni.gestionavis.bo;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Field(name = "login")
    private String pseudo;

    @Field(name = "quantity_ordered")
    @EqualsAndHashCode.Exclude
    private int quantiteCommandee;
}
