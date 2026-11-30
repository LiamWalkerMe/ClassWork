package cs112.ud3.character;

import java.util.Objects;

public class GameCharacter {

    private String name;
    private int skinTone;
    private int hairStyle;
    private int shirtColor;
    private int pantColor;
    private Pet pet;
    private Weapon weapon;

    // -------------------------------------------------------------------------
    // Constructors Group
    // -------------------------------------------------------------------------

    /**
     * No-argument constructor.
     */
    public GameCharacter() {
        this.name = "default_character";
        this.skinTone = 0;
        this.hairStyle = 1;
        this.shirtColor = 1;
        this.pantColor = 1;
        this.pet = new Pet("default_pet", 1);
        this.weapon = new Weapon("default_weapon", 1);
    }

    public GameCharacter(String name, int skinTone, int hairColor, int shirtColor, int pantColor, Pet pet, Weapon weapon) {
        this.name = name;
        this.skinTone = skinTone;
        this.hairStyle = hairColor;
        this.shirtColor = shirtColor;
        this.pantColor = pantColor;
        this.pet = pet;
        this.weapon = weapon;
    }


    public GameCharacter(GameCharacter other) {
        this.name = other.name;
        this.skinTone = other.skinTone;
        this.hairStyle = other.hairStyle;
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

    public int getHairStyle() {
        return hairStyle;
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

    public void setHairStyle(int hairStyle) {
        this.hairStyle = hairStyle;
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

    /**
     * Returns a string representation of the pet.
     *
     * @return a string representation of the pet.
     */
    @Override
    public String toString() {
        return "GameCharacter{" +
                "name='" + name + '\'' +
                ", skinTone=" + skinTone +
                ", hairColor=" + hairStyle +
                ", shirtColor=" + shirtColor +
                ", pantColor=" + pantColor +
                ", pet=" + pet +
                ", weapon=" + weapon +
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
        if (!(obj instanceof GameCharacter))
            return false;
        GameCharacter other = (GameCharacter) obj;
        return skinTone == other.skinTone &&
                hairStyle == other.hairStyle &&
                shirtColor == other.shirtColor &&
                pantColor == other.pantColor &&
                Objects.equals(name, other.name) &&
                Objects.equals(pet, other.pet) &&
                Objects.equals(weapon, other.weapon);
    }
}