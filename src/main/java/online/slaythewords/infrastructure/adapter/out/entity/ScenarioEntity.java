package online.slaythewords.infrastructure.adapter.out.entity;

import jakarta.persistence.*;
import online.slaythewords.domain.model.enums.Difficulty;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "scenarios")
public class ScenarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty")
    private Difficulty difficulty;

    @Column(name = "context")
    private String context;

    @Column(name = "opening_question")
    private String openingQuestion;

    @OneToMany(mappedBy = "scenario", cascade = CascadeType.REMOVE)
    private List<FightEntity> fights;

}
