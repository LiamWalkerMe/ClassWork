public class Tea extends CaffeinatedBeverage {
    private int brewTemp;

    // CONSTRUCTORS //

    /**
     * Default constructor, sets name to "No Name" and ounces + price + brew temp to
     * 0;
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public Tea() {
        this.setName("No Name");
        this.setOunces(0);
        this.setPrice(0);
        this.setBrewTemp(0);
    }

    /**
     * Sets name, ounces, and price from provided.
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public Tea(String name, int ounces, double price, int brewTemp) {
        this.setAll(name, ounces, price, brewTemp);

    }

    /**
     * Copy constructor, copies all parameters to a new Object
     * 
     * @param name
     * @param ounces
     * @param price
     */
    public Tea(Tea other) {
        this.setAll(other.getName(), other.getOunces(), other.getPrice(), other.brewTemp);

    }

    // GETTERS //
    /**
     * 
     * @return brew tempurature
     */
    public int getBrewTemp() {
        return this.brewTemp;
    }

    // SETTERS //
    /**
     * Sets the brew tempurature, no error check
     * 
     * @param brew tempurature
     */
    public void setBrewTemp(int brewTemp) {
        this.brewTemp = brewTemp;
    }

    /**
     * Sets all the variables in the Tea class
     * 
     * @param name
     * @param ounces
     * @param price
     * @param brewTemp
     */
    public void setAll(String name, int ounces, double price, int brewTemp) {
        this.setName(name);
        this.setOunces(ounces);
        this.setPrice(price);
        this.setBrewTemp(brewTemp);
    }

    // OTHER REQUIRED CLASSES //
    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass())
            return false;
        Tea that = (Tea) o;
        return this.getOunces() == that.getOunces() &&
                Double.compare(this.getPrice(), that.getPrice()) == 0 &&
                this.getName().equals(that.getName()) &&
                this.brewTemp == that.brewTemp;
    }

    @Override
    public String toString() {
        return "Tea: " + this.getName() + ", " + this.getOunces() + " ounces, brewed @" + this.brewTemp + "°C, $"
                + this.getPrice() + "\n";
    }
}
