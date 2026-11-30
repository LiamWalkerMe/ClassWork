package cs112.ud2.character;

import java.util.Objects;

/**
 * The Pet class represents a pet with a name, type, and age.
 */
public class Pet {

    // Fields
    private String name;
    private String type;
    private int age;

    /**
     * No-argument constructor.
     */
    public Pet() {
        this.name = "Fido";
        this.type = "Dog";
        this.age = 1;
    }

    /**
     * All-argument constructor.
     *
     * @param name the pet's name
     * @param type the pet's type/species
     * @param age  the pet's age
     */
    public Pet(String name, String type, int age) {
        this.name = name;
        this.type = type;
        this.age = age;
    }

    /**
     * Copy constructor for Pet.
     *
     * @param other the Pet instance to copy.
     */
    public Pet(Pet other) {
        this.name = other.name;
        this.type = other.type;
        this.age = other.age;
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
    public String getType() {
        return type;
    }

    /**
     * Gets the pet's age.
     *
     * @return the pet's age.
     */
    public int getAge() {
        return age;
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
     * @param type the type to set.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Sets the pet's age.
     *
     * @param age the age to set.
     */
    public void setAge(int age) {
        this.age = age;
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
                ", type='" + type + '\'' +
                ", age=" + age +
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
        if (!(obj instanceof Pet))
            return false;
        Pet other = (Pet) obj;
        return age == other.age &&
                Objects.equals(name, other.name) &&
                Objects.equals(type, other.type);
    }
}