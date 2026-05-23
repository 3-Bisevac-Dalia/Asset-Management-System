public class Asset implements Comparable<Asset> {

    private String name;
    private int quantity;

    public Asset() {
        name = "";
        quantity = 0;
    }

    public Asset(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Asset other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return "Asset Name: " + name + ", Quantity: " + quantity;
    }

    @Override
    public boolean equals(Object obj) {

        if (obj instanceof Asset) {
            Asset other = (Asset) obj;

            return this.name.equalsIgnoreCase(other.name)
                    && this.quantity == other.quantity;
        }

        return false;
    }
}