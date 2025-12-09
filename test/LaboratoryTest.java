import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LaboratoryTest {

    private Laboratory laboratory;

    @Test
    public void testInitializationWithEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{}));
    }
    @Test
    public void testInitializationWithValidList() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"});

        assertEquals(0, laboratory.getQuantity("flour"));
        assertEquals(0, laboratory.getQuantity("sugar"));
        assertEquals(0, laboratory.getQuantity("egg"));
        assertThrows(IllegalArgumentException.class, () -> laboratory.getQuantity("milk"));
    }

    @Test
    public void testInitializationWithDuplicateSubstanceInList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{"flour", "sugar", "flour"}));
    }

    @Test
    public void testInitializationWithNullArgument() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(null));
    }
}