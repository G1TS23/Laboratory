import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Laboratory {

    private final List<String> substances = new ArrayList<>();

    public Laboratory(String[] substances) {
        if (substances.length == 0) {
            throw new IllegalArgumentException();
        }
        for (String substance : substances) {
            if (this.substances.contains(substance)) {
                throw new IllegalArgumentException();
            } else {
                this.substances.add(substance);
            }
        }
    }

    public double getQuantity(String substance) {
        if (!substances.contains(substance)) {
            throw new IllegalArgumentException();
        }
        return 0;
    }

    public void add(String substance, double quantity) {
    }
}
