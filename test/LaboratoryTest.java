import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class LaboratoryTest {

    private Laboratory laboratory;
    private final HashMap<String, HashMap<String, Double>> mockReactions = new HashMap<>();

    @BeforeEach
    public void setup() {
        mockReactions.put("cake", new HashMap<>(){{
            put("flour", 2.0);
            put("sugar", 1.0);
        }});
    }

    @Test
    public void testInitializationWithEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{}, mockReactions));
    }
    @Test
    public void testInitializationWithValidList() {
        laboratory = assertDoesNotThrow(() -> new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));

        assertEquals(0, laboratory.getQuantity("flour"));
        assertEquals(0, laboratory.getQuantity("sugar"));
        assertEquals(0, laboratory.getQuantity("egg"));
        assertThrows(IllegalArgumentException.class, () -> laboratory.getQuantity("milk"));
    }

    @Test
    public void testInitializationWithDuplicateSubstanceInList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{"flour", "sugar", "flour"}, mockReactions));
    }

    @Test
    public void testInitializationWithNullArgument() {
        assertThrows(NullPointerException.class, () -> new Laboratory(null, mockReactions));
    }

    @Test
    public void testAddQuantityToKnownSubstance() {
        laboratory = assertDoesNotThrow(() -> new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
        assertDoesNotThrow(() -> laboratory.add("flour", 5));
        assertEquals(5, laboratory.getQuantity("flour"));
    }

    @Test
    public void testAddQuantityToUnknownSubstance() {
        laboratory = assertDoesNotThrow(() -> new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
        assertThrows(IllegalArgumentException.class, () -> laboratory.add("milk", 5));
    }

    @Test
    public void testAddNegativeQuantity() {
        assertDoesNotThrow(() -> laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
        assertThrows(IllegalArgumentException.class, () -> laboratory.add("sugar", -3));
    }

    @Test
    public void testMultipleAdditions() {
        assertDoesNotThrow(() -> laboratory = new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
        assertDoesNotThrow(() -> laboratory.add("egg", 2));
        assertDoesNotThrow(() -> laboratory.add("egg", 3));
        assertEquals(5, laboratory.getQuantity("egg"));
    }

    @Test
    public void testAddZeroQuantity() {
        laboratory = assertDoesNotThrow(() -> new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
        assertThrows(IllegalArgumentException.class, () -> laboratory.add("sugar", 0));
    }

    @Test
    public void testAddDecimalQuantity() {
        laboratory = assertDoesNotThrow(() -> new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
        assertDoesNotThrow(() -> laboratory.add("sugar", 2.5));
        assertEquals(2.5, laboratory.getQuantity("sugar"));
    }

    @Test
    public void testAddNullSubstance() {
        laboratory = assertDoesNotThrow(() -> new Laboratory(new String[]{"flour", "sugar", "egg"}, mockReactions));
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

    @Test
    public void testInitWithValidReactions(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
            }});
        }};
        assertDoesNotThrow(() -> new Laboratory(substances, reactions));
    }

    @Test
    public void testInitWithNullReactions(){
        String[] substances = {"flour", "sugar", "egg"};
        assertThrows(
                NullPointerException.class,
                () -> new Laboratory(substances, null));
    }

    @Test
    public void initWithReactionsWithoutSubstance(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>());
        }};
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(substances, reactions));
    }

    @Test
    public void testInitWithReactionsWithOneQuantityOfOneSubstance(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 1.0);
            }});
        }};
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(substances, reactions));
    }

    @Test
    public void testInitWithReactionsWithMoreThanOneQuantityOfOneSubstance(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
        }};
        assertDoesNotThrow(() -> new Laboratory(substances, reactions));
    }

    @Test
    public void testInitWithReactionsWithUnknownSubstance(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("milk", 2.0);
            }});
        }};
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(substances, reactions));
    }

    @Test
    public void testInitWithValidReactionsStoresProduct(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
            }});
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertEquals(0.0, laboratory.getQuantity("cake"));
        assertEquals(0.0, laboratory.getQuantity("omelet"));
    }

    @Test
    public void testInitWithReactionsWithProduct() {
        String[] substances = {"flour", "sugar", "egg", "mushroom"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
            put("mushroom omelet", new HashMap<>(){{
                put("omelet", 1.0);
                put("mushroom", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertEquals(0.0, laboratory.getQuantity("omelet"));
        assertEquals(0.0, laboratory.getQuantity("mushroom omelet"));
    }

    @Test
    public void testInitWithReactionsWithInvalidReactionProduct() {
        String[] substances = {"flour", "sugar", "egg", "mushroom"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 1.0);
            }});
            put("mushroom omelet", new HashMap<>(){{
                put("omelet", 1.0);
                put("mushroom", 3.0);
            }});
        }};
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(substances, reactions));
    }

    @Test
    public void testAddProduct() {
        String[] substances = {"flour", "sugar", "egg", "mushroom"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertDoesNotThrow(() -> laboratory.add("omelet", 2.0));
        assertEquals(2.0, laboratory.getQuantity("omelet"));
    }

    @Test
    public void testMakeReaction() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertDoesNotThrow(() -> laboratory.add("flour", 4.0));
        assertDoesNotThrow(() -> laboratory.add("sugar", 2.0));
        assertDoesNotThrow(() -> laboratory.add("egg", 6.0));
        assertEquals(4.0, laboratory.getQuantity("flour"));
        assertEquals(2.0, laboratory.getQuantity("sugar"));
        assertEquals(6.0, laboratory.getQuantity("egg"));

        assertDoesNotThrow(() -> laboratory.make("cake", 1.0));
        assertEquals(2.0, laboratory.getQuantity("flour"));
        assertEquals(1.0, laboratory.getQuantity("sugar"));
        assertEquals(3.0, laboratory.getQuantity("egg"));
        assertEquals(1.0, laboratory.getQuantity("cake"));
    }

    @Test
    public void testMakeUnknownReaction() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertThrows(IllegalArgumentException.class, () -> laboratory.make("omelet", 1.0));
    }

    @Test
    public void testMakeKnownReactionWithZeroQuantity() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertThrows(IllegalArgumentException.class, () -> laboratory.make("cake", 0.0));
    }

    @Test
    public void testMakeKnownReactionWithNegativeQuantity() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertThrows(IllegalArgumentException.class, () -> laboratory.make("cake", -1.0));
    }

    @Test
    public void testMakeKnownReactionWithDecimalQuantity() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertDoesNotThrow(() -> laboratory.add("flour", 4.0));
        assertDoesNotThrow(() -> laboratory.add("sugar", 2.0));
        assertDoesNotThrow(() -> laboratory.add("egg", 6.0));
        assertEquals(4.0, laboratory.getQuantity("flour"));
        assertEquals(2.0, laboratory.getQuantity("sugar"));
        assertEquals(6.0, laboratory.getQuantity("egg"));

        assertDoesNotThrow(() -> laboratory.make("cake", 0.5));
        assertEquals(3.0, laboratory.getQuantity("flour"));
        assertEquals(1.5, laboratory.getQuantity("sugar"));
        assertEquals(4.5, laboratory.getQuantity("egg"));
        assertEquals(0.5, laboratory.getQuantity("cake"));
    }

    @Test
    public void testMakeKnownReactionWithInsufficientStock() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));
        assertDoesNotThrow(() -> laboratory.add("flour", 2.0));
        assertDoesNotThrow(() -> laboratory.add("sugar", 1.0));
        assertDoesNotThrow(() -> laboratory.add("egg", 2.0));
        assertEquals(2.0, laboratory.getQuantity("flour"));
        assertEquals(1.0, laboratory.getQuantity("sugar"));
        assertEquals(2.0, laboratory.getQuantity("egg"));

        assertDoesNotThrow(() -> laboratory.make("cake", 1.0));

        assertEquals(0.6666666666666667, laboratory.getQuantity("flour"));
        assertEquals(0.33333333333333337, laboratory.getQuantity("sugar"));
        assertEquals(0.0, laboratory.getQuantity("egg"));
        assertEquals(0.6666666666666666, laboratory.getQuantity("cake"));
    }

    @Test
    public void testMakeUnknownReactionButKnownSubstance() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("flour", 2.0));
        assertDoesNotThrow(() -> laboratory.add("sugar", 1.0));
        assertEquals(2.0, laboratory.getQuantity("flour"));
        assertEquals(1.0, laboratory.getQuantity("sugar"));
        assertThrows(IllegalArgumentException.class, () -> laboratory.make("flour", 1.0));
    }

    @Test
    public void testMakeKnownReactionWithMoreThanOneReaction() {
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
            }});
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("flour", 2.0));
        assertDoesNotThrow(() -> laboratory.add("sugar", 1.0));
        assertDoesNotThrow(() -> laboratory.add("egg", 3.0));
        assertEquals(2.0, laboratory.getQuantity("flour"));
        assertEquals(1.0, laboratory.getQuantity("sugar"));


        assertDoesNotThrow(() -> laboratory.make("cake", 1.0));
        assertEquals(3.0, laboratory.getQuantity("egg"));
        assertEquals(0.0, laboratory.getQuantity("flour"));
        assertEquals(0.0, laboratory.getQuantity("sugar"));
        assertEquals(1.0, laboratory.getQuantity("cake"));
    }

    @Test
    public void testMakeTheMostOfOneReaction(){
        String[] substances = {"flour", "sugar", "egg"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("cake", new HashMap<>(){{
                put("flour", 2.0);
                put("sugar", 1.0);
            }});
        }};
        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("flour", 4.0));
        assertDoesNotThrow(() -> laboratory.add("sugar", 1.0));
        assertEquals(4.0, laboratory.getQuantity("flour"));
        assertEquals(1.0, laboratory.getQuantity("sugar"));

        assertDoesNotThrow(() -> laboratory.make("cake", 2.0));
        assertEquals(2.0, laboratory.getQuantity("flour"));
        assertEquals(0.0, laboratory.getQuantity("sugar"));
        assertEquals(1.0, laboratory.getQuantity("cake"));
    }

    @Test
    public void testMakeReactionInAnotherReactionWhenNeeded() {
        String[] substances = {"flour", "sugar", "egg", "mushroom"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
            put("mushroom omelet", new HashMap<>(){{
                put("omelet", 1.0);
                put("mushroom", 3.0);
            }});
        }};

        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("egg", 10.0));
        assertDoesNotThrow(() -> laboratory.add("mushroom", 10.0));
        assertDoesNotThrow(() -> laboratory.make("mushroom omelet", 1.0));

        assertEquals(7.0, laboratory.getQuantity("egg"));
        assertEquals(7.0, laboratory.getQuantity("mushroom"));
        assertEquals(1.0, laboratory.getQuantity("mushroom omelet"));
    }

    @Test
    public void testMakeTheMostOfReactionInAnotherReactionWhenNeeded() {
        String[] substances = {"flour", "sugar", "egg", "mushroom"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
            put("mushroom omelet", new HashMap<>(){{
                put("omelet", 1.0);
                put("mushroom", 3.0);
            }});
        }};

        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("egg", 2.0));
        assertDoesNotThrow(() -> laboratory.add("mushroom", 10.0));
        assertDoesNotThrow(() -> laboratory.make("mushroom omelet", 1.0));

        assertEquals(0.0, laboratory.getQuantity("egg"));
        assertEquals(8.0, laboratory.getQuantity("mushroom"));
        assertEquals(0.6666666666666666, laboratory.getQuantity("mushroom omelet"));
    }

    @Test
    public void testTP() {
        String[] substances = {"B", "D"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("A", new HashMap<>(){{
                put("B", 1.0);
                put("C", 1.0);
            }});
            put("C", new HashMap<>(){{
                put("A", 0.2);
                put("D", 1.0);
            }});
        }};

        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("B", 1.0));
        assertDoesNotThrow(() -> laboratory.add("C", 0.5));
        assertDoesNotThrow(() -> laboratory.add("A", 0.1));
        assertDoesNotThrow(() -> laboratory.add("D", 0.5));

        assertDoesNotThrow(() -> laboratory.make("A", 1));

        assertEquals(0.0, laboratory.getQuantity("B"));
        assertEquals(0.0, laboratory.getQuantity("C"));
        assertEquals(0.0, laboratory.getQuantity("D"));
        assertEquals(1, laboratory.getQuantity("A"));
    }

    @Test
    public void testMakeTheRestOfReactionInAnotherReaction() {
        String[] substances = {"flour", "sugar", "egg", "mushroom"};
        HashMap<String, HashMap<String, Double>> reactions = new HashMap<>(){{
            put("omelet", new HashMap<>(){{
                put("egg", 3.0);
            }});
            put("mushroom omelet", new HashMap<>(){{
                put("omelet", 1.0);
                put("mushroom", 3.0);
            }});
        }};

        laboratory = assertDoesNotThrow(() -> new Laboratory(substances, reactions));

        assertDoesNotThrow(() -> laboratory.add("egg", 3.0));
        assertDoesNotThrow(() -> laboratory.add("mushroom", 10.0));
        assertDoesNotThrow(() -> laboratory.add("omelet", 0.5));

        assertDoesNotThrow(() -> laboratory.make("mushroom omelet", 1.0));

        assertEquals(0.0, laboratory.getQuantity("omelet"));
        assertEquals(1.5, laboratory.getQuantity("egg"));
        assertEquals(7, laboratory.getQuantity("mushroom"));
        assertEquals(1.0, laboratory.getQuantity("mushroom omelet"));
    }
}