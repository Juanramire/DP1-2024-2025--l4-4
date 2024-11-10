package es.us.dp1.l4_04_24_25.Upstream.statistic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.validation.ConstraintViolationException;

@ExtendWith(MockitoExtension.class)
public class AchievementServiceTest {

    @Mock
    private AchievementRepository achievementRepository;

    @InjectMocks
    private AchievementService achievementService;

    private Achievement achievement;

    @BeforeEach
    public void setUp() {
        achievement = new Achievement();
        achievement.setId(1);
        achievement.setName("Test Achievement");
    }

    @Test
    public void testGetAchievements() {
        // Arrange
        List<Achievement> achievements = Arrays.asList(achievement, new Achievement());
        when(achievementRepository.findAll()).thenReturn(achievements);

        // Act
        List<Achievement> result = achievementService.getAchievements();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(achievementRepository, times(1)).findAll();
    }

    @Test
    public void testGetById_Success() {
        // Arrange
        when(achievementRepository.findById(achievement.getId())).thenReturn(Optional.of(achievement));

        // Act
        Achievement result = achievementService.getById(achievement.getId());

        // Assert
        assertNotNull(result);
        assertEquals(achievement.getId(), result.getId());
        verify(achievementRepository, times(1)).findById(achievement.getId());
    }

    @Test
    public void testGetById_NotFound() {
        // Arrange
        when(achievementRepository.findById(anyInt())).thenReturn(Optional.empty());

        // Act
        Achievement result = achievementService.getById(5);

        // Assert
        assertNull(result);
        verify(achievementRepository, times(1)).findById(5);
    }

    @Test
    public void testSaveAchievement_Valid() {
        // Arrange
        when(achievementRepository.save(achievement)).thenReturn(achievement);

        // Act
        Achievement result = achievementService.saveAchievement(achievement);

        // Assert
        assertNotNull(result);
        assertEquals("Test Achievement", result.getName());
        verify(achievementRepository, times(1)).save(achievement);
    }

    @Test
    public void testSaveAchievement_Invalid() {
        // Arrange
        Achievement invalidAchievement = new Achievement(); // Missing required fields
        when(achievementRepository.save(invalidAchievement)).thenThrow(ConstraintViolationException.class);

        // Act & Assert
        assertThrows(ConstraintViolationException.class, () -> achievementService.saveAchievement(invalidAchievement));
        verify(achievementRepository, times(1)).save(invalidAchievement);
    }

    @Test
    public void testDeleteAchievementById() {
        // Act
        achievementService.deleteAchievementById(achievement.getId());

        // Assert
        verify(achievementRepository, times(1)).deleteById(achievement.getId());
    }

    @Test
    public void testGetAchievementByName() {
        // Arrange
        when(achievementRepository.findByName(achievement.getName())).thenReturn(achievement);

        // Act
        Achievement result = achievementService.getAchievementByName("Test Achievement");

        // Assert
        assertNotNull(result);
        assertEquals("Test Achievement", result.getName());
        verify(achievementRepository, times(1)).findByName("Test Achievement");
    }
}
