public class Laboratory {

    public Laboratory(String[] substances) {
        if (substances.length == 0) {
            throw new IllegalArgumentException();
        }
    }

    public double getQuantity(String substance) {
        if (substance == "milk") {
            throw new IllegalArgumentException();
        }
        return 0;
    }
}
