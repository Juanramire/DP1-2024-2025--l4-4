package es.us.dp1.l4_04_24_25.your_game_name.user;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import es.us.dp1.l4_04_24_25.your_game_name.match.Match;
import es.us.dp1.l4_04_24_25.your_game_name.model.BaseEntity;
import es.us.dp1.l4_04_24_25.your_game_name.player.Player;
import es.us.dp1.l4_04_24_25.your_game_name.statistic.Achievement;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "appusers")
public class User extends BaseEntity {

	@Column(unique = true)
	String username;

	String password;

	@NotNull
	@ManyToOne(optional = false)
	@JoinColumn(name = "authority")
	Authorities authority;

	public Boolean hasAuthority(String auth) {
		return authority.getAuthority().equals(auth);
	}

	public Boolean hasAnyAuthority(String... authorities) {
		Boolean cond = false;
		for (String auth : authorities) {
			if (auth.equals(authority.getAuthority()))
				cond = true;
		}
		return cond;
	}

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
    private List<Player> players;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
    private List<Match> matches = new ArrayList<>();

	@OneToMany
	@JoinColumn(name = "achievement_id")
	private List<Achievement> achievements;


	// Método para añadir una partida a la lista del User
	public void addMatch(Match match) {
        matches.add(match);
        match.setUser(this);  // Asegura que el Match también conozca al User
    }

	// Método para eliminar una partida de la lista del User
	public void removeMatch(Match match) {
		matches.remove(match);
	}

	//FALTA LISTA DE AMIGOS (List<User>)
	//FALTA IMPLEMENTAR STATISTICS
}
