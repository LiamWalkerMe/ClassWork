public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // ---------------------------
        // Create Weapon instances
        // ---------------------------
        Weapon defaultWeapon = new Weapon();
        Weapon customWeapon = new Weapon("Healing Staff", 3);

        // ---------------------------
        // Create Pet instances
        // ---------------------------
        Pet defaultPet = new Pet();
        Pet customPet = new Pet("Whiskers", "Cat", 2);

        // ---------------------------
        // Create Healer instances
        // ---------------------------
        Healer healer1 = new Healer();
        healer1.setName("Healer One");
        healer1.setLevel(4);
        healer1.setHealth(90);
        healer1.setMoney(150.0);
        healer1.setPet(defaultPet);
        healer1.setWeapon(defaultWeapon);

        Healer healer2 = new Healer("Mercy", 5, 80, 200.0, customPet, customWeapon);

        // ---------------------------
        // Create a target character for testing interactions
        // ---------------------------
        Healer target = new Healer("Target", 3, 60, 150.0, defaultPet, defaultWeapon);

        // ---------------------------
        // Test special ability
        // ---------------------------
        System.out.println("\n== Testing special ability ==");
        System.out.println("Target health before special ability: " + target.getHealth());
        healer2.specialAbility(target);
        System.out.println("Target health after special ability: " + target.getHealth());

        // ---------------------------
        // Test attack method
        // ---------------------------
        System.out.println("\n== Testing attack ==");
        System.out.println("Target health before attack: " + target.getHealth());
        boolean attackSuccess = healer2.attack(target);
        System.out.println("Attack success: " + attackSuccess);
        System.out.println("Target health after attack: " + target.getHealth());

        // ---------------------------
        // Test heal method
        // ---------------------------
        System.out.println("\n== Testing heal ==");
        System.out.println("Target health before healing: " + target.getHealth());
        boolean healSuccess = healer2.heal(target);
        System.out.println("Heal success: " + healSuccess);
        System.out.println("Target health after healing: " + target.getHealth());

        // ---------------------------
        // Test toString and equals using copy constructors
        // ---------------------------
        System.out.println("\n== Testing toString and equals ==");
        Healer healer2Copy = new Healer(
                healer2.getName(),
                healer2.getLevel(),
                healer2.getHealth(),
                healer2.getMoney(),
                new Pet(healer2.getPet()),
                new Weapon(healer2.getWeapon()));
        System.out.println("Healer2: " + healer2);
        System.out.println("Healer2 Copy: " + healer2Copy);
        System.out.println("Healer2 equals healer2 copy: " + healer2.equals(healer2Copy));
    }
}