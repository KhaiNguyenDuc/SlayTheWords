package online.slaythewords.domain.model;

import online.slaythewords.domain.model.enums.Difficulty;

import java.util.List;
import java.util.UUID;

public class Scenarios {

    private UUID id;
    private Difficulty difficulty;
    private String context;
    private String openingQuestion;
    private List<Fights> fights;

}
