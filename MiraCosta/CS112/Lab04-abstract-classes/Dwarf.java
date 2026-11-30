public class Dwarf extends GameCharacter {

    public Dwarf(String name, String classType, String alignment, int gold, int expPoints, int hitPoints, int armorClass, Weapon weapon1, Weapon weapon2) {
        super(name, classType, alignment, gold, expPoints, hitPoints, armorClass, weapon1, weapon2);
    }

    @Override
    /**
     * Increases the other characters weapon damage and armor class by 1
     */
    public void assist(GameCharacter other) {
        Weapon betterWeapon = other.getWeapon1();
        betterWeapon.setDamage(betterWeapon.getDamage() + 1);
        other.setWeapon1(betterWeapon);

        other.setArmorClass(other.getArmorClass() + 1);
    }

    @Override
    /**
     * Decreases other characters hit points by armor class divided by 3
     */
    public boolean attack(GameCharacter other) {
        int maxDamage = this.getArmorClass() / 3;

        if (other.getHitPoints() > maxDamage) {
            other.setHitPoints(other.getHitPoints() - maxDamage);
            return true;
        } else {
            return false;
        }

    }

}
