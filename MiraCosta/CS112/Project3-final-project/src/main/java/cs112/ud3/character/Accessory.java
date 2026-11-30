package cs112.ud3.character;

import java.util.Objects;

public abstract class Accessory {

    private String name;
    private int style;

    // -------------------------------------------------------------------------
    // Constructors Group
    // -------------------------------------------------------------------------

    /**
     * No-argument constructor.
     */
    public Accessory() {
        this.name = "default_accessory";
        this.style = 1;
    }

    /**
     * All-argument constructor.
     *
     * @param name the pet's name
     * @param type the pet's type/species
     * @param age  the pet's age
     */
    public Accessory(String name, int type, int age) {
        this.name = name;
        this.style = type;
    }

    /**
     * Copy constructor for Pet.
     *
     * @param other the Pet instance to copy.
     */
    public Accessory(Accessory other) {
        this.name = other.name;
        this.style = other.style;
    }

    // -------------------------------------------------------------------------
    // Getters Group
    // -------------------------------------------------------------------------

    /**
     * Gets the pet's name.
     *
     * @return the pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the pet's type.
     *
     * @return the pet's type.
     */
    public int getStyle() {
        return style;
    }

    // -------------------------------------------------------------------------
    // Setters Group
    // -------------------------------------------------------------------------

    /**
     * Sets the pet's name.
     *
     * @param name the name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the pet's type.
     *
     * @param style the type to set.
     */
    public void setStyle(int style) {
        this.style = style;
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
                "name='" + name + '\'' +
                ", type='" + style + '\'' +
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
        if (!(obj instanceof Accessory))
            return false;
        Accessory other = (Accessory) obj;
        return Objects.equals(name, other.name) &&
                Objects.equals(style, other.style);

    }


}
