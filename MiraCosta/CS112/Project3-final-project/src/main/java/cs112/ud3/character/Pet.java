package cs112.ud3.character;

import java.util.Objects;

public class Pet extends Accessory{

    // -------------------------------------------------------------------------
    // Constructors Group
    // -------------------------------------------------------------------------

    /**
     * No-argument constructor.
     */
    public Pet() {
        super.setName("default_pet");
        super.setStyle(1);
    }

    /**
     * All-argument constructor.
     *
     * @param name the pet's name
     * @param style the pet's type/species
     */
    public Pet(String name, int style) {
        super.setName(name);
        super.setStyle(style);
    }

    /**
     * Copy constructor for Pet.
     *
     * @param other the Pet instance to copy.
     */
    public Pet(Pet other) {
        super.setName(other.getName());
        super.setStyle(other.getStyle());
    }

    // -------------------------------------------------------------------------
    // Overridden Methods: toString and equals
    // -------------------------------------------------------------------------

    /**
     * Returns a string representation of the pet.
     *
     * @return a string representation of the pet.
     */
    @Override
    public String toString() {
        return "Pet{" +
                "name='" + super.getName() + '\'' +
                ", type='" + super.getStyle() + '\'' +
                '}';
    }

    /**
     * Compares this pet to the specified object.
     *
     * @param obj the object to compare this pet with.
     * @return true if the specified object is equal to this pet; false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Weapon))
            return false;
        Weapon other = (Weapon) obj;
        return Objects.equals(super.getName(), other.getName()) &&
                Objects.equals(super.getStyle(), other.getStyle());

    }
}