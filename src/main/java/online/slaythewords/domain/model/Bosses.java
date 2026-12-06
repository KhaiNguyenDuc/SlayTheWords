package online.slaythewords.domain.model;

import online.slaythewords.domain.model.enums.Level;
import java.util.List;
import java.util.UUID;

public class Bosses {

    private UUID id;
    private String name;
    private Level level;
    private int maxHp;
    private String persona;
    private List<Fights> fightsList;

}
