import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Laboratory {

    private final HashMap<String, Double> substances = new HashMap<>();
    private final HashMap<String, Double> products = new HashMap<>();

    public Laboratory(String[] substances, HashMap<String, HashMap<String, Double>> reactions) {
        if (substances.length == 0) {
            throw new IllegalArgumentException("Substance list cannot be empty");
        }
        if (reactions.isEmpty()) {
            throw new IllegalArgumentException("Reactions cannot be empty");
        }

        for (String substance : substances) {
            if (this.substances.containsKey(substance)) {
                throw new IllegalArgumentException("Duplicate substance: " + substance);
            } else {
                this.substances.put(substance, 0.0);
            }
        }

        for (Map.Entry<String , HashMap<String, Double>> entry : reactions.entrySet()) {
            if (entry.getValue().isEmpty()) {
                throw new IllegalArgumentException("Reactions must contain at least one substance");
            }
            for (Map.Entry<String, Double> substance : entry.getValue().entrySet()) {
                if (entry.getValue().size() == 1 && substance.getValue() <= 1.0) {
                    throw new IllegalArgumentException("Standalone substance quantities must greater than 1.0");
                } else {
                    if (!this.substances.containsKey(substance.getKey()) && !reactions.containsKey(substance.getKey())) {
                        throw new IllegalArgumentException("Substance in reactions not found in substance nor product list: " + substance.getKey());
                    } else {
                        System.out.println("Adding product: " + entry.getKey());
                        this.products.put(entry.getKey(), 0.0);
                    }
                }
            }
        }
    }

    public double getQuantity(String substance) {
        if (!substances.containsKey(substance) && !products.containsKey(substance)) {
            throw new IllegalArgumentException("Substance not found");
        }
        if (products.containsKey(substance)) {
            return products.get(substance);
        }
        return substances.get(substance);
    }

    public void add(String substance, double quantity) {
        if (substance == null) {
            throw new NullPointerException("Substance cannot be null");
        }
        if (!substances.containsKey(substance) && !products.containsKey(substance)) {
            throw new IllegalArgumentException("Substance not found");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (products.containsKey(substance)) {
            products.compute(substance, (_, currentQuantity) -> currentQuantity + quantity);
        } else {
            substances.compute(substance, (_, currentQuantity) -> currentQuantity + quantity);
        }
    }
}
