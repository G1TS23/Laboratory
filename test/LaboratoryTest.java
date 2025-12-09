import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class LaboratoryTest {

    private Laboratory laboratory;

    @Test
    public void testInitializationWithEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{}, new HashMap<>()));
    }
    @Test
    public void testInitializationWithValidList() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());

        assertEquals(0, laboratory.getQuantity("flour"));
        assertEquals(0, laboratory.getQuantity("sugar"));
        assertEquals(0, laboratory.getQuantity("egg"));
        assertThrows(IllegalArgumentException.class, () -> laboratory.getQuantity("milk"));
    }

    @Test
    public void testInitializationWithDuplicateSubstanceInList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{"flour", "sugar", "flour"}, new HashMap<>()));
    }

    @Test
    public void testInitializationWithNullArgument() {
        assertThrows(NullPointerException.class, () -> new Laboratory(null, new HashMap<>()));
    }

    @Test
    public void testAddQuantityToKnownSubstance() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        laboratory.add("flour", 5);
        assertEquals(5, laboratory.getQuantity("flour"));
    }

    @Test
    public void testAddQuantityToUnknownSubstance() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        assertThrows(IllegalArgumentException.class, () -> laboratory.add("milk", 5));
    }

    @Test
    public void testAddNegativeQuantity() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        assertThrows(IllegalArgumentException.class, () -> laboratory.add("sugar", -3));
    }

    @Test
    public void testMultipleAdditions() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        laboratory.add("egg", 2);
        laboratory.add("egg", 3);
        assertEquals(5, laboratory.getQuantity("egg"));
    }

    @Test
    public void testAddZeroQuantity() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        assertThrows(IllegalArgumentException.class, () -> laboratory.add("sugar", 0));
    }

    @Test
    public void testAddDecimalQuantity() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        laboratory.add("sugar", 2.5);
        assertEquals(2.5, laboratory.getQuantity("sugar"));
    }

    @Test
    public void testAddNullSubstance() {
        laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, new HashMap<>());
        assertThrows(NullPointerException.class, () -> laboratory.add(null, 5));
    }

    @Test
    public void testInitWithEmptyReactions(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>();
        assertThrows(
                IllegalArgumentException.class,
                () -> new Laboratory(substances, reactions));
        }
}