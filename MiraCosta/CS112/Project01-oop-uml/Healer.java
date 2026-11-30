/**
 * The Healer class extends GameCharacter and provides specific implementations
 * for the specialAbility, attack, and heal methods as defined in the UML
 * diagram.
 */
public class Healer extends GameCharacter {

    /**
     * No-argument constructor.
     * Calls the parent (GameCharacter) no-argument constructor.
     */
    public Healer() {
        super();
    }

    /**
     * All-argument constructor.
     * 
     * @param name   the name of the character
     * @param level  the level of the character
     * @param health the health of the character
     * @param money  the money of the character
     * @param pet    the pet of the character
     * @param weapon the weapon of the character
     */
    public Healer(String name, int level, int health, double money, Pet pet, Weapon weapon) {
        super(name, level, health, money, pet, weapon);
    }

    /**
     * Uses a special healing ability on the specified target.
     * 
     * @param target the GameCharacter on whom to use the special ability.
     */
    @Override
    public void specialAbility(GameCharacter target) {
        if (target != null) {
            // For example: restore a large chunk of the target's health
            int healAmount = 30;
            target.setHealth(target.getHealth() + healAmount);
            System.out.println(getName() + " used a powerful healing ability on "
                    + target.getName() + " for " + healAmount + " health!");
        }
    }

    /**
     * Attacks the specified target. Returns true if the attack was successful,
     * false otherwise.
     * 
     * @param target the GameCharacter being attacked.
     * @return true if the target was valid and attack was performed; false
     *         otherwise.
     */
    @Override
    public boolean attack(GameCharacter target) {
        if (target != null && target.getHealth() > 0) {
            // Healers typically deal less damage
            int damage = 5;
            target.setHealth(target.getHealth() - damage);
            System.out.println(getName() + " attacks " + target.getName()
                    + " for " + damage + " damage!");
            return true;
        }
        return false;
    }

    /**
     * Heals the specified target. Returns true if the heal was successful, false
     * otherwise.
     * 
     * @param target the GameCharacter to heal.
     * @return true if the target was valid and healing was performed; false
     *         otherwise.
     */
    @Override
    public boolean heal(GameCharacter target) {
        if (target != null && target.getHealth() > 0) {
            int healAmount = 10;
            target.setHealth(target.getHealth() + healAmount);
            System.out.println(getName() + " healed " + target.getName()
                    + " for " + healAmount + " health!");
            return true;
        }
        return false;
    }
}