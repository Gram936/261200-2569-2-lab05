public interface Character {
    void attack(RPG_character target);
    void ult(RPG_character target);
    void equip(Item Itemchar);
    void unequip();
    void levelup();
    void gurd();
    void getStatus();
}
