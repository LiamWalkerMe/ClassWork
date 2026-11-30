public class Elf extends GameCharacter {

    public Elf(String name, String classType, String alignment, int gold, int expPoints, int hitPoints, int armorClass,
            Weapon weapon1, Weapon weapon2) {
        super(name, classType, alignment, gold, expPoints, hitPoints, armorClass, weapon1, weapon2);
    }

    @Override
    /**
     * Increases the other characters gold and hit points by 1
     */
    public void assist(GameCharacter other) {
        other.setGold(other.getGold() + 1);
        other.setHitPoints(other.getHitPoints() + 1);
    }

    /**
     * Decreases other characters hit points by 1
     */
    @Override
    public boolean attack(GameCharacter other) {

        other.setHitPoints(other.getHitPoints() - 1);
        return true;

    }

}
