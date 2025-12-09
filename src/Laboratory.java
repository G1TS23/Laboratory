import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Laboratory {

    private final HashMap<String, Double> substances = new HashMap<>();

    public Laboratory(String[] substances) {
        if (substances.length == 0) {
            throw new IllegalArgumentException();
        }
        for (String substance : substances) {
            if (this.substances.containsKey(substance)) {
                throw new IllegalArgumentException();
            } else {
                this.substances.put(substance, 0.0);
            }
        }
    }

    public double getQuantity(String substance) {
        if (!substances.containsKey(substance)) {
            throw new IllegalArgumentException();
        }
        return substances.get(substance);
    }

    public void add(String substance, double quantity) {
        if (!substances.containsKey(substance)) {
            throw new IllegalArgumentException();
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException();
        }
        substances.compute(substance, (k, currentQuantity) -> currentQuantity + quantity);
    }
}
