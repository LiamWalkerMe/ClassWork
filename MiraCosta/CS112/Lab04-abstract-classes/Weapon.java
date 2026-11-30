public class Weapon {
    private String name;
    private int damage;
    private int range;
    private int attackBonus;

    // CONSTRUCTORS //
    /**
     * Default constructor, sets every int to zero and names to default name
     */
    public Weapon() {
        this.name = "default_weapon";
        this.damage = 0;
        this.range = 0;
        this.attackBonus = 0;
    }

    /**
     * Constructor, sets all provided variables
     * @param name
     * @param damage
     * @param range
     * @param attackBonus
     */
    public Weapon(String name, int damage, int range, int attackBonus) {
        this.name = name;
        this.damage = damage;
        this.range = range;
        this.attackBonus = attackBonus;
    }

    // GETTERS //
    /**
     * 
     * @return name of weapon
     */
    public String getName() {
        return name;
    }

    /**
     * 
     * @return damage of weapon
     */
    public int getDamage() {
        return damage;
    }

    /**
     * 
     * @return range of weapon
     */
    public int getRange() {
        return range;
    }

    /**
     * 
     * @return attack bonus on weapon
     */
    public int getAttackBonus() {
        return attackBonus;
    }

    // SETTERS //
    /**
     * Sets name, error check if name is null
     * @param name
     */
    public void setName(String name) {
        if (name == null) {
            System.out.println("Error: name provided is null");
            System.exit(0);
        } else {
            this.name = name;
        }
    }

    /**
     * Sets damage, error check if damage is < 0
     * @param damage
     */
    public void setDamage(int damage) {
        if (damage < 0) {
            System.out.println("Error: damage provided was less than zero");
            this.damage = 0;
        } else {
            this.damage = damage;
        }
    }

    /**
     * Sets range, error check if range is < 0
     */
    public void setRange(int range) {
        if (range < 0) {
            System.out.println("Error: range provided was less than zero");
            this.range = 0;
        } else {
            this.range = range;
        }
    }

    /**
     * Sets attack bonus, error check if attack bonus is < 0
     * @param attackBonus
     */
    public void setAttackBonus(int attackBonus) {
        if (attackBonus < 0) {
            System.out.println("Error: Attack Bonus provided was less than zero");
            this.attackBonus = 0;
        } else {
            this.attackBonus = attackBonus;
        }
    }

    // OTHER REQUIRED METHODS //
    /**
     * Returns weapon details in String form
     */
    @Override
    public String toString() {
        return name + "'s Weapon Stats - Damage: " + damage + " - Range: " + range + " - Attack Bonus: " + attackBonus;
    }

    /**
     * Checks if two weapons are equal
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;

        Weapon weapon = (Weapon) obj;

        return damage == weapon.damage &&
                range == weapon.range &&
                attackBonus == weapon.attackBonus &&
                name.equals(weapon.name);
    }

}
