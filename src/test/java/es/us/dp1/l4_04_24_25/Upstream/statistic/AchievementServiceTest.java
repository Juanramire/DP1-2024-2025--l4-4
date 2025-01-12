package es.us.dp1.l4_04_24_25.Upstream.statistic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import es.us.dp1.l4_04_24_25.Upstream.statistics.Statistics;
import es.us.dp1.l4_04_24_25.Upstream.statistics.StatisticsRepository;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;

class AchievementServiceTest {

    @Mock
    private AchievementRepository achievementRepository;

    @Mock
    private UserService userService;

    @Mock
    private StatisticsRepository statisticsRepository;

    @InjectMocks
    private AchievementService achievementService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAchievements() {
        // Arrange
        Achievement achievement1 = new Achievement();
        achievement1.setName("Achievement 1");
        Achievement achievement2 = new Achievement();
        achievement2.setName("Achievement 2");

        when(achievementRepository.findAll()).thenReturn(List.of(achievement1, achievement2));

        // Act
        List<Achievement> result = achievementService.getAchievements();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Achievement 1", result.get(0).getName());
        assertEquals("Achievement 2", result.get(1).getName());
        verify(achievementRepository, times(1)).findAll();
    }

    @Test
    void testGetById_Found() {
        // Arrange
        Achievement achievement = new Achievement();
        achievement.setName("Achievement Found");

        when(achievementRepository.findById(1)).thenReturn(Optional.of(achievement));

        // Act
        Achievement result = achievementService.getById(1);

        // Assert
        assertNotNull(result);
        assertEquals("Achievement Found", result.getName());
        verify(achievementRepository, times(1)).findById(1);
    }

    @Test
    void testGetById_NotFound() {
        // Arrange
        when(achievementRepository.findById(1)).thenReturn(Optional.empty());

        // Act
        Achievement result = achievementService.getById(1);

        // Assert
        assertNull(result);
        verify(achievementRepository, times(1)).findById(1);
    }

    @Test
    void testSaveAchievement() {
        // Arrange
        Achievement achievement = new Achievement();
        achievement.setName("New Achievement");

        when(achievementRepository.save(achievement)).thenReturn(achievement);

        // Act
        Achievement result = achievementService.saveAchievement(achievement);

        // Assert
        assertNotNull(result);
        assertEquals("New Achievement", result.getName());
        verify(achievementRepository, times(1)).save(achievement);
    }

    @Test
    void testDeleteAchievementById() {
        // Arrange
        int id = 1;

        // Act
        achievementService.deleteAchievementById(id);

        // Assert
        verify(achievementRepository, times(1)).deleteById(id);
    }

    @Test
    void testGetAchievementByName_Found() {
        // Arrange
        Achievement achievement = new Achievement();
        achievement.setName("Achievement Name");

        when(achievementRepository.findByName("Achievement Name")).thenReturn(achievement);

        // Act
        Achievement result = achievementService.getAchievementByName("Achievement Name");

        // Assert
        assertNotNull(result);
        assertEquals("Achievement Name", result.getName());
        verify(achievementRepository, times(1)).findByName("Achievement Name");
    }

    @Test
    void testGetAchievementByName_NotFound() {
        // Arrange
        when(achievementRepository.findByName("Unknown Name")).thenReturn(null);

        // Act
        Achievement result = achievementService.getAchievementByName("Unknown Name");

        // Assert
        assertNull(result);
        verify(achievementRepository, times(1)).findByName("Unknown Name");
    }

    @Test
    void testConstructor_GamesPlayed() {
        // Arrange
        Achievement achievement = new Achievement();
        achievement.setName("Games Played Achievement");
        achievement.setDescription("Play <THRESHOLD> games.");
        achievement.setBadgeImage("games_badge.png");
        achievement.setThreshold(10);
        achievement.setMetric(Metric.GAMES_PLAYED);

        Statistics statistics = new Statistics();
        statistics.setMatchesPlayed(8);

        // Act
        AchievementStatus achievementStatus = new AchievementStatus(achievement, statistics);

        // Assert
        assertEquals("Games Played Achievement", achievementStatus.getName());
        assertEquals("Play <THRESHOLD> games.", achievementStatus.getDescription());
        assertEquals("games_badge.png", achievementStatus.getBadgeImage());
        assertEquals(10, achievementStatus.getThreshold());
        assertEquals(8, achievementStatus.getActualValue());
    }

    @Test
    void testConstructor_Victories() {
        // Arrange
        Achievement achievement = new Achievement();
        achievement.setName("Victories Achievement");
        achievement.setDescription("Win <THRESHOLD> games.");
        achievement.setBadgeImage("victories_badge.png");
        achievement.setThreshold(5);
        achievement.setMetric(Metric.VICTORIES);

        Statistics statistics = new Statistics();
        statistics.setMatchesWon(3);

        // Act
        AchievementStatus achievementStatus = new AchievementStatus(achievement, statistics);

        // Assert
        assertEquals("Victories Achievement", achievementStatus.getName());
        assertEquals("Win <THRESHOLD> games.", achievementStatus.getDescription());
        assertEquals("victories_badge.png", achievementStatus.getBadgeImage());
        assertEquals(5, achievementStatus.getThreshold());
        assertEquals(3, achievementStatus.getActualValue());
    }

    @Test
    void testConstructor_UnknownMetric() {
        // Arrange
        Achievement achievement = new Achievement();
        achievement.setName("Unknown Metric Achievement");
        achievement.setDescription("Achievement with unknown metric.");
        achievement.setBadgeImage("unknown_badge.png");
        achievement.setThreshold(15);
        achievement.setMetric(null); // Métrica desconocida

        Statistics statistics = new Statistics();

        // Act
        AchievementStatus achievementStatus = new AchievementStatus(achievement, statistics);

        // Assert
        assertEquals("Unknown Metric Achievement", achievementStatus.getName());
        assertEquals("Achievement with unknown metric.", achievementStatus.getDescription());
        assertEquals("unknown_badge.png", achievementStatus.getBadgeImage());
        assertEquals(15, achievementStatus.getThreshold());
        assertNull(achievementStatus.getActualValue(), "The actualValue should be null for an unknown or null metric.");
    }
}
