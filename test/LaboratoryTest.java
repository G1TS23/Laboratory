import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LaboratoryTest {

    private Laboratory laboratory;

    @Test
    public void testInitializationWithEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> new Laboratory(new String[]{}));
    }

}