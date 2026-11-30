public class YerbaMate extends Tea {
    private int numPasses;

    // CONSTRUCTORS //

    /**
     * Default constructor, sets name to "No Name" and ounces + price to 0;
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public YerbaMate() {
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
    public YerbaMate(String name, int ounces, double price, int brewTemp, int numPasses) {
        this.setAll(name, ounces, price, brewTemp);

    }

    /**
     * Copy constructor, copies all parameters to a new Object
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public YerbaMate(YerbaMate other) {
        this.setAll(other.getName(), other.getOunces(), other.getPrice(), other.getBrewTemp());
        this.numPasses = other.numPasses;

    }

    // SETTERS //
    /**
     * 
     */
    public void passMate() {
        this.numPasses++;
        System.out.println("Mate has been passed, number of passes is now " + this.numPasses);

    }

    // GETTERS //
    /**
     * 
     * @return number of passes the YerbaMate has been through
     */
    public int getNumPasses() {
        return this.numPasses;
    }

    // OTHER REQUIRED METHODS //
    /**
     * Adds an amount of ounces to the YerbaMate
     * 
     * @param ounces
     */
    public void refill(int ounces) {
        this.setOunces(ounces + this.getOunces());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass())
            return false;
        YerbaMate that = (YerbaMate) o;
        return this.getOunces() == that.getOunces() &&
                Double.compare(this.getPrice(), that.getPrice()) == 0 &&
                this.getName().equals(that.getName()) &&
                this.getBrewTemp() == that.getBrewTemp() &&
                this.numPasses == that.numPasses;
    }

    @Override
    public String toString() {
        return "Tea: " + this.getName() + ", " + this.getOunces() + " ounces, brewed @" + this.getBrewTemp() + "°C, $"
                + this.getPrice() + ", " + this.numPasses + " passes so far\n";
    }

}
