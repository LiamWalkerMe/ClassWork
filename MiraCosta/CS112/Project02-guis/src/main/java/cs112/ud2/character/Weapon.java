package cs112.ud2.character;

import java.util.Objects;

/**
 * The Weapon class represents a weapon with a name and a damage value.
 */
public class Weapon {

    // Fields
    private String name;
    private int damage;
    private int range;

    /**
     * No-argument constructor.
     */
    public Weapon() {
        this.name = "Sword";
        this.damage = 5;
        this.range = 1;
    }

    /**
     * All-argument constructor.
     *
     * @param name   the name of the weapon
     * @param damage the damage value of the weapon
     */
    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    /**
     * Copy constructor for Weapon.
     *
     * @param other the Weapon instance to copy.
     */
    public Weapon(Weapon other) {
        this.name = other.name;
        this.damage = other.damage;
    }

    // -------------------------------------------------------------------------
    // Getters Group
    // -------------------------------------------------------------------------

    /**
     * Gets the name of the weapon.
     *
     * @return the weapon's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the damage value of the weapon.
     *
     * @return the weapon's damage.
     */
    public int getDamage() {
        return damage;
    }

    // -------------------------------------------------------------------------
    // Setters Group
    // -------------------------------------------------------------------------

    /**
     * Sets the name of the weapon.
     *
     * @param name the name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the damage value of the weapon.
     *
     * @param damage the damage to set.
     */
    public void setDamage(int damage) {
        this.damage = damage;
    }

    // -------------------------------------------------------------------------
    // Overridden Methods: toString and equals
    // -------------------------------------------------------------------------

    /**
     * Returns a string representation of the weapon.
     *
     * @return a string representation of the weapon.
     */
    @Override
    public String toString() {
        return "Weapon{" +
                "name='" + name + '\'' +
                ", damage=" + damage +
                '}';
    }

    /**
     * Compares this weapon to the specified object.
     *
     * @param obj the object to compare with.
     * @return true if this weapon is equal to the specified object; false
     *         otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Weapon))
            return false;
        Weapon other = (Weapon) obj;
        return damage == other.damage &&
                Objects.equals(name, other.name);
    }
}