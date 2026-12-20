package online.slaythewords.infrastructure.adapter.out.entity;

import jakarta.persistence.*;
import online.slaythewords.domain.model.enums.FightStatus;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "fights")
public class FightEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
    private PlayerEntity player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "boss_id")
    private BossEntity boss;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scenario_id")
    private ScenarioEntity scenario;

    @OneToMany(mappedBy = "fight", cascade = CascadeType.REMOVE)
    private List<TurnEntity> turns;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private FightStatus fightStatus;

    @Column(name = "player_hp")
    private int player_hp;

    @Column(name = "boss_hp")
    private int boss_hp;

    @Column(name = "current_question")
    private String currentQuestion;

    @Version
        @Column(name = "version")
        private long version;
}
