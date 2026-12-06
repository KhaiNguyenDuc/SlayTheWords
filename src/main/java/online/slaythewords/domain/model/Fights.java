package online.slaythewords.domain.model;

import online.slaythewords.domain.model.enums.FightStatus;
import java.util.UUID;

public class Fights {

    private UUID id;
    private Players player;
    private Bosses boss;
    private Scenarios scenario;
    private FightStatus fightStatus;
    private int player_hp;
    private int boss_hp;
    private String currentQuestion;
    private long version;
}
