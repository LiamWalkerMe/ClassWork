public class Main {
    public static void main(String[] args) {
        Weapon weapon1 = new Weapon("Sword", 3, 2, 0);
        Weapon weapon2 = new Weapon("Bow", 1, 10, 0);
        Elf myElf = new Elf("Legolas", "Wizard", "Lawful Good", 10, 10, 5, 10, weapon1, weapon2);

        Weapon weapon3 = new Weapon("Pickaxe", 5, 3, 0);
        Weapon weapon4 = new Weapon("Shovel", 3, 1, 0);
        Dwarf myDwarf = new Dwarf("Gimil", "Sorceror", "Lawful Evil", 8, 8, 4, 10, weapon3, weapon4);

        System.out.println("\n");
        System.out.println("Character 1:");
        System.out.println();
        System.out.println(myElf.toString());
        System.out.println("\n");
        System.out.println("Character 2:");
        System.out.println();
        System.out.println(myDwarf.toString());
        System.out.println("\n");


        System.out.println("Character 1 attacks Character 2 resulting in a decrease in Character 2's Hit Points:");
        myElf.attack(myDwarf);

        System.out.println("\n");
        System.out.println("Character 1:");
        System.out.println();
        System.out.println(myElf.toString());
        System.out.println("\n");
        System.out.println("Character 2:");
        System.out.println();
        System.out.println(myDwarf.toString());
        System.out.println("\n");

    }
}