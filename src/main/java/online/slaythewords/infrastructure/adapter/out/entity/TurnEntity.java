package online.slaythewords.infrastructure.adapter.out.entity;

import jakarta.persistence.*;
import online.slaythewords.domain.model.enums.Grade;

import java.util.UUID;

@Entity
@Table(name = "turns")
public class TurnEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @JoinColumn(name = "fight_id")
    private FightEntity fight;

    @Column(name = "turn_number")
    private int turnNumber;

    @Column(name = "question")
    private String question;

    @Column(name = "player_answer")
    private String playerAnswer;

    @Enumerated(EnumType.STRING)
    @Column(name = "grade")
    private Grade grade;

    @Column(name = "boss_reaction")
    private String bossReaction;

    @Column(name = "tip")
    private String tip;

    @Column(name = "player_hp_after")
    private int player_hp_after;

    @Column(name = "boss_hp_after")
    private int boss_hp_after;

}
