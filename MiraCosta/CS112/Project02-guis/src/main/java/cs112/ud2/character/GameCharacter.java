package cs112.ud2.character;

import java.util.Objects;

/**
 * Abstract class representing a game character.
 */
public class GameCharacter {

    // Fields from the UML diagram
    private String name;

    private int skinTone;
    private int hairColor;
    private int shirtColor;
    private int pantColor;
    private Pet pet;
    private Weapon weapon;

    // -------------------------------------------------------------------------
    // Constructors Group
    // -------------------------------------------------------------------------

    public GameCharacter() {
        this.name = "Unknown Hero";
        this.pet = new Pet("Fido", "Dog", 1);
        this.weapon = new Weapon("Wooden Sword", 10);
    }

    public GameCharacter(String name, int skinTone, int hairColor, int shirtColor, int pantColor, Pet pet, Weapon weapon) {
        this.name = name;
        this.skinTone = skinTone;
        this.hairColor = hairColor;
        this.shirtColor = shirtColor;
        this.pantColor = pantColor;
        this.pet = pet;
        this.weapon = weapon;
    }


    public GameCharacter(GameCharacter other) {
        this.name = other.name;
        this.skinTone = other.skinTone;
        this.hairColor = other.hairColor;
        this.shirtColor = other.shirtColor;
        this.pantColor = other.pantColor;
        this.pet = other.pet != null ? new Pet(other.pet) : null;
        this.weapon = other.weapon != null ? new Weapon(other.weapon) : null;
    }

    // -------------------------------------------------------------------------
    // Getters Group
    // -------------------------------------------------------------------------

    public String getName() {
        return name;
    }

    public Pet getPet() {
        return pet;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public int getSkinTone() {
        return skinTone;
    }

    public int getHairColor() {
        return hairColor;
    }

    public int getShirtColor() {
        return shirtColor;
    }

    public int getPantColor() {
        return pantColor;
    }

    // -------------------------------------------------------------------------
    // Setters Group
    // -------------------------------------------------------------------------

    public void setName(String name) {
        this.name = name;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void setSkinTone(int skinTone) {
        this.skinTone = skinTone;
    }

    public void setHairColor(int hairColor) {
        this.hairColor = hairColor;
    }

    public void setShirtColor(int shirtColor) {
        this.shirtColor = shirtColor;
    }

    public void setPantColor(int pantColor) {
        this.pantColor = pantColor;
    }

    // -------------------------------------------------------------------------
    // Overridden Methods: toString and equals
    // -------------------------------------------------------------------------


    @Override
    public String toString() {
        return "GameCharacter{" +
                "name='" + name + '\'' +
                ", skinTone=" + skinTone +
                ", hairColor=" + hairColor +
                ", shirtColor=" + shirtColor +
                ", pantColor=" + pantColor +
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
        return skinTone == other.skinTone &&
                hairColor == other.hairColor &&
                shirtColor == other.shirtColor &&
                pantColor == other.pantColor &&
                Objects.equals(name, other.name) &&
                Objects.equals(pet, other.pet) &&
                Objects.equals(weapon, other.weapon);
    }
}