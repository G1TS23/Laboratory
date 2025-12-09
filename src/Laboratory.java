import java.util.Arrays;
import java.util.List;

public class Laboratory {

    private final List<String> substances;

    public Laboratory(String[] substances) {
        if (substances.length == 0) {
            throw new IllegalArgumentException();
        }
        this.substances = Arrays.asList(substances);
    }

    public double getQuantity(String substance) {
        if (!substances.contains(substance)) {
            throw new IllegalArgumentException();
        }
        return 0;
    }
}
