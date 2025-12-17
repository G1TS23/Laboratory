import java.util.HashMap;
import java.util.Map;

public class Laboratory {

    private final HashMap<String, Double> substances = new HashMap<>();
    private final HashMap<String, HashMap<String, Double>> reactions = new HashMap<>();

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
                computeSubstance(substance, 0.0);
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
                        computeSubstance(entry.getKey(), 0.0);
                        this.reactions.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
    }

    public double getQuantity(String substance) {
        if (!isReferenced(substance)) {
            throw new IllegalArgumentException("Substance not found");
        }
        return substances.get(substance);
    }

    public void add(String substance, double quantity) {
        if (substance == null) {
            throw new NullPointerException("Substance cannot be null");
        }
        if (!isReferenced(substance)) {
            throw new IllegalArgumentException("Substance not found");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        computeSubstance(substance, substances.get(substance) + quantity);
    }

    public void make(String reaction, double quantity) {
        if (!reactions.containsKey(reaction)) {
            throw new IllegalArgumentException("Reaction not found");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        HashMap<String, Double> expectedReaction = reactions.get(reaction);
        HashMap<String, Double> requiredSubstances = new HashMap<>();
        double maxQuantity = 1;
        for (Map.Entry<String, Double> substance : expectedReaction.entrySet()) {
            String substanceName = substance.getKey();
            double requiredQuantity = substance.getValue() * quantity;
            if (substances.get(substanceName) == 0) {
                try{
                    make(substanceName, requiredQuantity);
                } catch (IllegalArgumentException e){
                    throw new IllegalArgumentException("Insufficient quantity of substance: " + substanceName);
                }
            }
            if (substances.get(substanceName) < requiredQuantity && substances.get(substanceName) != 0) {
                try{
                make(substanceName, requiredQuantity);
                } catch (IllegalArgumentException e){
                    System.out.println(e.getMessage());
                }
                if(substances.get(substanceName) != requiredQuantity) {
                    maxQuantity = Math.min(substances.get(substanceName) / (substance.getValue() * quantity), maxQuantity);
                }
            }
            requiredSubstances.put(substanceName, requiredQuantity);
        }
        computeSubstances(requiredSubstances, maxQuantity);
        computeSubstance(reaction, substances.get(reaction) + quantity * maxQuantity);
    }

    private void computeSubstance(String substance, double quantity) {
        this.substances.put(substance, quantity);
    }

    private void computeSubstances(HashMap<String, Double> substances, double factor) {
        for (Map.Entry<String, Double> entry : substances.entrySet()) {
            computeSubstance(entry.getKey(), this.substances.get(entry.getKey()) - entry.getValue() * factor);
        }
    }

    private boolean isReferenced(String item) {
        return substances.containsKey(item);
    }
}
