import java.util.Objects;

/**
 * Abstract class representing a game character.
 */
public abstract class GameCharacter {

    // Fields from the UML diagram
    private String name;
    private int level;
    private int health;
    private double money;
    private Pet pet;
    private Weapon weapon;

    /**
     * No-argument constructor.
     */
    /**
     * No-argument constructor with default values.
     */
    public GameCharacter() {
        this.name = "Unknown Hero";
        this.level = 1;
        this.health = 100;
        this.money = 100.0;
        this.pet = new Pet("Fido", "Dog", 1);
        this.weapon = new Weapon("Wooden Sword", 10);
    }

    /**
     * All-argument constructor.
     *
     * @param name   the character's name
     * @param level  the character's level
     * @param health the character's health
     * @param money  the character's money
     * @param pet    the character's pet
     * @param weapon the character's weapon
     */
    public GameCharacter(String name, int level, int health, double money, Pet pet, Weapon weapon) {
        this.name = name;
        this.level = level;
        this.health = health;
        this.money = money;
        this.pet = pet;
        this.weapon = weapon;
    }

    /**
     * Copy constructor for GameCharacter.
     *
     * @param other the GameCharacter instance to copy.
     */
    public GameCharacter(GameCharacter other) {
        this.name = other.name;
        this.level = other.level;
        this.health = other.health;
        this.money = other.money;
        this.pet = other.pet != null ? new Pet(other.pet) : null;
        this.weapon = other.weapon != null ? new Weapon(other.weapon) : null;
    }

    // -------------------------------------------------------------------------
    // Getters Group
    // -------------------------------------------------------------------------

    /**
     * Returns the name of the game character.
     *
     * @return the character's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the level of the game character.
     *
     * @return the character's level.
     */
    public int getLevel() {
        return level;
    }

    /**
     * Returns the health of the game character.
     *
     * @return the character's health.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Returns the money of the game character.
     *
     * @return the character's money.
     */
    public double getMoney() {
        return money;
    }

    /**
     * Returns the pet of the game character.
     *
     * @return the character's pet.
     */
    public Pet getPet() {
        return pet;
    }

    /**
     * Returns the weapon of the game character.
     *
     * @return the character's weapon.
     */
    public Weapon getWeapon() {
        return weapon;
    }

    // -------------------------------------------------------------------------
    // Setters Group
    // -------------------------------------------------------------------------

    /**
     * Sets the name of the game character.
     *
     * @param name the name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the level of the game character.
     *
     * @param level the level to set.
     */
    public void setLevel(int level) {
        this.level = level;
    }

    /**
     * Sets the health of the game character.
     *
     * @param health the health to set.
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Sets the money of the game character.
     *
     * @param money the money to set.
     */
    public void setMoney(double money) {
        this.money = money;
    }

    /**
     * Sets the pet of the game character.
     *
     * @param pet the pet to set.
     */
    public void setPet(Pet pet) {
        this.pet = pet;
    }

    /**
     * Sets the weapon of the game character.
     *
     * @param weapon the weapon to set.
     */
    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    // -------------------------------------------------------------------------
    // Special Methods Group (Abstract Methods)
    // -------------------------------------------------------------------------

    /**
     * Performs the special ability of the game character.
     */
    public abstract void specialAbility(GameCharacter target);

    /**
     * Performs an attack action.
     */
    public abstract boolean attack(GameCharacter target);

    /**
     * Heals the game character.
     */
    public abstract boolean heal(GameCharacter target);

    // -------------------------------------------------------------------------
    // Overridden Methods: toString and equals
    // -------------------------------------------------------------------------

    /**
     * Returns a string representation of the game character.
     *
     * @return a string representation of the game character.
     */
    @Override
    public String toString() {
        return "GameCharacter{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", health=" + health +
                ", money=" + money +
                ", pet=" + pet +
                ", weapon=" + weapon +
                '}';
    }

    /**
     * Compares this game character to the specified object.
     *
     * @param obj the object to compare with.
     * @return true if the specified object is equal to this game character; false
     *         otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof GameCharacter))
            return false;
        GameCharacter other = (GameCharacter) obj;
        return level == other.level &&
                health == other.health &&
                Double.compare(other.money, money) == 0 &&
                Objects.equals(name, other.name) &&
                Objects.equals(pet, other.pet) &&
                Objects.equals(weapon, other.weapon);
    }
}