package online.slaythewords.domain.model;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class Players {

    private UUID id;
    private String name;
    private List<Fights> fightsList;
}
