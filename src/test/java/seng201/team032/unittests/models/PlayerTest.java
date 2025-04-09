package seng201.team032.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team032.models.NameException;
import seng201.team032.models.Player;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests that the user cannot set an invalid value for the player's name or the game's season length, as these are the
 * only attributes the user will have manual control over in the final product
 * @author jan169
 */
class PlayerTest {
    private Player player;

    /**
     * Before each test, we start with a player that has default attributes and is guaranteed to be in a valid state.
     * This way, we test the setters instead of having to construct a unique player object every time
     */
    @BeforeEach
    void setup() {
        player = new Player();
    }

    @Test
    void testShortSeasonLength() {
        assertThrows(IllegalArgumentException.class, () -> player.setSeasonLength(4));
    }

    @Test
    void testLongSeasonLength() {
        assertThrows(IllegalArgumentException.class, () -> player.setSeasonLength(16));
    }

    @Test
    void testMediumSeasonLength() {
        assertDoesNotThrow(() -> player.setSeasonLength(10));
    }

    @Test
    void testShortName() {
        NameException exception = assertThrows(NameException.class, () -> player.setName("ab"));
        assertEquals("Name must be between 3 and 15 characters in length", exception.getMessage());
    }

    @Test
    void testLongName() {
        NameException exception = assertThrows(NameException.class, () -> player.setName("abbabsabsabasbsb"));
        assertEquals("Name must be between 3 and 15 characters in length", exception.getMessage());
    }

    @Test
    void testMediumName() {
        assertDoesNotThrow(() -> player.setName("John Smith123"));
    }

    @Test
    void testSpecialName() {
        NameException exception = assertThrows(NameException.class, () -> player.setName("!#&^%*asdf "));
        assertEquals("Name cannot contain special characters", exception.getMessage());
    }
}
