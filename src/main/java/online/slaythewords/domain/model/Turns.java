package online.slaythewords.domain.model;

import online.slaythewords.domain.model.enums.Grade;
import java.util.UUID;

public class Turns {

    private UUID id;
    private Fights fight;
    private int turnNumber;
    private String question;
    private String playerAnswer;
    private Grade grade;
    private String bossReaction;
    private String tip;
    private int player_hp_after;
    private int boss_hp_after;

}
