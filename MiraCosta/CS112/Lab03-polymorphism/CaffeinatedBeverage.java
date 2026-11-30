public class CaffeinatedBeverage {
    private String name;
    private int ounces;
    private double price;

    // CONSTRUCTORS //

    /**
     * Default constructor, sets name to "No Name" and ounces + price to 0;
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public CaffeinatedBeverage() {
        this.setName("No Name");
        this.setOunces(0);
        this.setPrice(0);
    }

    /**
     * Sets name, ounces, and price from provided.
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public CaffeinatedBeverage(String name, int ounces, double price) {
        this.setName(name);
        this.setOunces(ounces);
        this.setPrice(price);
    }

    /**
     * Copy constructor, copies all parameters to a new Object
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public CaffeinatedBeverage(CaffeinatedBeverage other) {
        this.name = other.name;
        this.ounces = other.ounces;
        this.price = other.price;
    }

    // GETTERS //
    /**
     * 
     * @return the name
     */
    public String getName() {
        return this.name;
    }

    /**
     * 
     * @return the ounces
     */
    public int getOunces() {
        return this.ounces;
    }

    /**
     * 
     * @return the price
     */
    public double getPrice() {
        return this.price;
    }

    // SETTERS //
    /**
     * Sets the name from provided variable.
     * 
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the name from provided variable. Error check, has to be greater than or
     * equal to zero
     * 
     * @param ounces
     */
    public void setOunces(int ounces) {
        if (ounces >= 0) {
            this.ounces = ounces;
        } else {
            this.ounces = 0;
        }

    }

    /**
     * Sets the price from provided variable. Error check, has to be greater than or
     * equal to zero
     * 
     * @param price
     */
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 0;
        }

    }

    // OTHER REQUIRED CLASSES //
    /**
     * Error check on ounces
     * 
     * @param ounces
     * @return true if cup still has ounces left, return false if not
     */
    public boolean sip(int ounces) {

        if ((ounces - this.ounces) >= 0) {
            this.ounces -= ounces;
            return true;
        } else {
            this.ounces = 0;
            return false;
        }

    }

    @Override
    public String toString() {
        return "Caffinated Beverage: " + this.name + ", " + this.ounces + " ounces, $" + this.price + "\n";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass())
            return false;
        CaffeinatedBeverage that = (CaffeinatedBeverage) o;
        return this.ounces == that.ounces &&
                Double.compare(this.price, that.price) == 0 &&
                this.name.equals(that.name);
    }
}