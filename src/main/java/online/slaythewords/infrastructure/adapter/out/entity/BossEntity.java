package online.slaythewords.infrastructure.adapter.out.entity;

import jakarta.persistence.*;
import online.slaythewords.domain.model.enums.Level;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "bosses")
public class BossEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "level")
    private Level level;

    @Column(name = "max_hp")
    private int maxHp;

    @Column(name = "persona")
    private String persona;

    @OneToMany(mappedBy = "boss", cascade = CascadeType.REMOVE)
    private List<FightEntity> fightsList;

}
