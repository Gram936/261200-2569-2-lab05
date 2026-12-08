
public class lab5{

    static int passed = 0;
    static int failed = 0;

    public static void check(String testName, double actual, double expected) {
        if (Math.abs(actual - expected) < 0.0001) {
            System.out.println("[PASS] " + testName);
            passed++;
        } else {
            System.out.println("[FAIL] " + testName
                    + " | Expected: " + expected
                    + " | Actual: " + actual);
            failed++;
        }
    }

    public static void check(String testName, boolean actual, boolean expected) {
        if (actual == expected) {
            System.out.println("[PASS] " + testName);
            passed++;
        } else {
            System.out.println("[FAIL] " + testName);
            failed++;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== RPG CHARACTER TEST =====");

        // 1. Test Attack
        System.out.println("\n--- Attack Test ---");

        RPG_character player = new RPG_character(100, 10, 50, 1);
        RPG_character enemy = new RPG_character(100, 10, 50, 1);

        player.damage = 20;
        player.def = 0;

        player.attack(enemy);

        check("Normal Attack", enemy.hp, 80);

        // 2. Test Guard
        System.out.println("\n--- Guard Test ---");

        player.damage = 40;
        enemy.gurd();

        player.attack(enemy);

        check("Guard reduces damage", enemy.hp, 60);
        check("Guard resets after attack", enemy.gurdNow, false);

        // 3. Test Equip / Unequip
        System.out.println("\n--- Equipment Test ---");

        RPG_character warrior = new RPG_character(100, 10, 50, 1);
        warrior.damage = 20;

        Item sword = new RPG_Item(10, 5, 20, 15);

        warrior.equip(sword);

        check("Equip Max HP", warrior.maxhp, 120);
        check("Equip Max MP", warrior.maxmp, 65);
        check("Equip Damage", warrior.damage, 30);
        check("Equip Defense", warrior.def, 15);

        warrior.unequip();

        check("Unequip Max HP", warrior.maxhp, 100);
        check("Unequip Max MP", warrior.maxmp, 50);
        check("Unequip Damage", warrior.damage, 20);
        check("Unequip Defense", warrior.def, 10);
        check("Unequip Item", warrior.Itemchar == null, true);

        // 4. Test Berserker
        System.out.println("\n--- Berserker Test ---");

        berserker berserker = new berserker(100, 10, 50, 1);
        RPG_character target1 = new RPG_character(100, 10, 50, 1);

        berserker.damage = 20;
        berserker.ult(target1);

        check("Berserker HP cost", berserker.hp, 80);
        check("Berserker Ultimate Damage", target1.hp, 60);
        check("Berserker Aura", target1.haveAura1000, true);

        berserker.levelup();

        check("Berserker Level Up", berserker.level, 2);
        check("Berserker Max HP", berserker.maxhp, 120);
        check("Berserker Max MP", berserker.maxmp, 55);
        check("Berserker Damage", berserker.damage, 25);

        // 5. Test Mage
        System.out.println("\n--- Mage Test ---");

        mage mage = new mage(100, 10, 50, 1);
        RPG_character target2 = new RPG_character(100, 10, 50, 1);

        mage.damage = 20;
        mage.ult(target2);

        check("Mage Ultimate Damage", target2.hp, 30);
        check("Mage MP consumed", mage.mp, 0);
        check("Mage Aura", target2.haveAura1000, true);

        mage.levelup();

        check("Mage Level Up", mage.level, 2);
        check("Mage Max HP", mage.maxhp, 110);
        check("Mage Max MP", mage.maxmp, 60);

        // 6. Test Wand Passive
        System.out.println("\n--- Wand Passive Test ---");

        mage mage2 = new mage(100, 10, 50, 1);
        Item wand = new wand(5, 2, 10, 20);

        mage2.equip(wand);

        check("Wand doubles MP bonus", mage2.maxmp, 90);

        mage2.unequip();

        check("Wand passive reset", mage2.maxmp, 50);

        // 7. Test Dragon Slayer Passive
        System.out.println("\n--- Dragon Slayer Test ---");

        berserker berserker2 = new berserker(100, 10, 50, 1);
        Item dragon = new dragon_slayer(10, 5, 20, 10);

        berserker2.equip(dragon);

        check("Dragon Slayer doubles HP bonus",
                berserker2.maxhp, 140);

        check("Dragon Slayer doubles Damage",
                berserker2.damage, 20);

        berserker2.unequip();

        check("Dragon Slayer passive reset HP",
                berserker2.maxhp, 100);

        check("Dragon Slayer passive reset Damage",
                berserker2.damage, 0);

        // 8. Test Status
        System.out.println("\n--- Status Test ---");

        warrior.getStatus();

        // Summary
        System.out.println("\n===== TEST SUMMARY =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
