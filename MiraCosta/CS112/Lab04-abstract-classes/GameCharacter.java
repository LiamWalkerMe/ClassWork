public abstract class GameCharacter {

    private String name;
    private String classType;
    private String alignment;
    private int gold;
    private int expPoints;
    private int hitPoints;
    private int armorClass;
    private Weapon weapon1;
    private Weapon weapon2;

    // CONSTRUCTORS //

    /**
     * Default constructor, sets all String to default, all ints to 0, and all weapons to null
     */
    public GameCharacter() {
        this.name = "Default Character";
        this.classType = "Default Class Type";
        this.alignment = "Default Alignment";
        this.gold = 0;
        this.expPoints = 0;
        this.hitPoints = 0;
        this.armorClass = 0;
        this.weapon1 = null;
        this.weapon2 = null;
    }

    /**
     * Sets all variables
     * @param name
     * @param classType
     * @param alignment
     * @param gold
     * @param expPoints
     * @param hitPoints
     * @param armorClass
     * @param weapon1
     * @param weapon2
     */
    public GameCharacter(String name, String classType, String alignment, int gold, int expPoints, int hitPoints,
            int armorClass, Weapon weapon1, Weapon weapon2) {

        this.name = name;
        this.classType = classType;
        this.alignment = alignment;
        this.gold = gold;
        this.expPoints = expPoints;
        this.hitPoints = hitPoints;
        this.armorClass = armorClass;
        this.weapon1 = weapon1;
        this.weapon2 = weapon2;

    }

    // GETTERS //

    /**
     * 
     * @return name of Character, as String
     */
    public String getName() {
        return this.name;
    }

    /**
     * 
     * @return class of Character, as String
     */
    public String getClassType() {
        return this.classType;
    }

    /**
     * 
     * @return alignment of Character, as String
     */
    public String getAlignment() {
        return this.alignment;
    }

    /**
     * 
     * @return gold of Character, as int
     */
    public int getGold() {
        return this.gold;
    }

    /**
     * 
     * @return experience points of Character, as int
     */
    public int getExpPoints() {
        return this.expPoints;
    }

    /**
     * 
     * @return hit points of Character, as int
     */
    public int getHitPoints() {
        return this.hitPoints;
    }

    /**
     * 
     * @return armor class of Character, as int
     */
    public int getArmorClass() {
        return this.armorClass;
    }

    /**
     * 
     * @return weapon 1 of character, as Weapon Object
     */
    public Weapon getWeapon1() {
        return this.weapon1;
    }

    /**
     * 
     * @return weapon 2 of character, as Weapon Object
     */
    public Weapon getWeapon2() {
        return this.weapon2;
    }

    // SETTERS //

    /**
     * Sets name, error check if name is null
     * @param name
     */
    public void setName(String name) {
        if (name == null) {
            System.out.println("Error: name provided was null");
            System.exit(0);
        } else {
            this.name = name;
        }
    }

    /**
     * Sets class type, error check if class type is null
     * @param classType
     */
    public void setClassType(String classType) {
        if (classType == null) {
            System.out.println("Error: name provided was null");
            System.exit(0);
        } else {
            this.classType = classType;
        }
    }

    /**
     * Sets alignment, error check if alignment is null
     * @param alignment
     */
    public void setAlignment(String alignment) {
        if (alignment == null) {
            System.out.println("Error: alignment provided was null");
            System.exit(0);
        } else {
            this.alignment = alignment;
        }
    }

    /**
     * Sets gold, error check if gold is less than 0
     * @param gold
     */
    public void setGold(int gold) {
        if (gold < 0) {
            System.out.println("Error: gold provided was less than zero");
            this.gold = 0;
        } else {
            this.gold = gold;
        }

    }

    /**
     * Sets experience points, error check if points are less than 0
     */
    public void setExpPoints(int expPoints) {
        if (expPoints < 0) {
            System.out.println("Error: Exp Points provided was less than zero");
            this.expPoints = 0;
        } else {
            this.expPoints = expPoints;
        }
    }

    /**
     * Sets hit points, error check if hit points are less than 0
     * @param hitPoints
     */
    public void setHitPoints(int hitPoints) {
        if (hitPoints < 0) {
            System.out.println("Error: Hit Points provided was less than zero");
            this.hitPoints = 0;
        } else {
            this.hitPoints = hitPoints;
        }
    }

    /**
     * Sets armor class, error check if armor class is less than 0
     * @param armorClass
     */
    public void setArmorClass(int armorClass) {
        if (armorClass < 0) {
            System.out.println("Error: Armor Class provided was less than zero");
            this.armorClass = 0;
        } else {
            this.armorClass = armorClass;
        }
    }

    /**
     * Sets Weapon 1, no error check
     * @param weapon1
     */
    public void setWeapon1(Weapon weapon1) {
        this.weapon1 = weapon1;
    }
    /**
     * Sets Weapon 2, no error check
     * @param weapon2
     */
    public void setWeapon2(Weapon weapon2) {
        this.weapon2 = weapon2;
    }

    // ABSTRACT METHODS //

    public abstract void assist(GameCharacter other);

    public abstract boolean attack(GameCharacter other);

    // OTHER REQUIRED METHODS //

    @Override
    public String toString() {
        return name + "'s Stats - Class: " + classType + " - Alignment: " + alignment + " - Gold: " + gold
                + " - Exp Points: " + expPoints + " - Hit Points: " + hitPoints + " - Armor Class: " + armorClass
                + "\nWeapon 1 Stats: " + weapon1.toString() + "\nWeapon 2 Stats: " + weapon2.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;

        GameCharacter that = (GameCharacter) obj;

        return gold == that.gold &&
                expPoints == that.expPoints &&
                hitPoints == that.hitPoints &&
                armorClass == that.armorClass &&
                name.equals(that.name) &&
                classType.equals(that.classType) &&
                alignment.equals(that.alignment) &&
                ((weapon1 == null && that.weapon1 == null) || (weapon1 != null && weapon1.equals(that.weapon1))) &&
                ((weapon2 == null && that.weapon2 == null) || (weapon2 != null && weapon2.equals(that.weapon2)));
    }

}
