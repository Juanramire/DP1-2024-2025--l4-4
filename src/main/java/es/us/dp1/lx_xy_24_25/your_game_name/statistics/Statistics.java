package es.us.dp1.lx_xy_24_25.your_game_name.statistics;

import es.us.dp1.lx_xy_24_25.your_game_name.model.NamedEntity;
import jakarta.validation.constraints.NotBlank;

public class Statistics extends NamedEntity{
    @NotBlank
    private String description;
    @NotBlank
    private String matchesPlayed;

    
}
