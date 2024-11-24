package es.us.dp1.l4_04_24_25.Upstream.friends;

import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Friend extends BaseEntity{

    private String name;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Friend friends;

    
    
}
