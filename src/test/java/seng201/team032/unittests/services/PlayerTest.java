package seng201.team032.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team032.models.NameException;
import seng201.team032.models.Player;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    private Player player;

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
