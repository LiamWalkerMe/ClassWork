public class Asset implements Comparable<Asset> {
    private String name;
    private int quantity;

    /**
     * Default constructor
     * Error check: If string is null or quantity is less than 0
     * @param name
     * @param quantity
     */
    public Asset(String name, int quantity)  {
        if(name != null) {
            this.name = name;
        }  else {
            System.err.println("Error cannot add object because name is null.");
            System.exit(-1);
        }
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.err.println("Error cannot add object because quantity is 0 or negative.");
            System.exit(-1);
        }

    }

    /**
     * Returns name
     * @return name
     */
    public String getName() { return name; }

    /**
     * Returns quantity
     * @return quantity
     */
    public int getQuantity() { return quantity; }

    @Override
    public int compareTo(Asset other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Quantity: " + quantity;
    }

}