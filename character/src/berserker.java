public class berserker extends RPG_character {

    public berserker(double hp, double def, double mp, int level) {
        super(hp, def, mp, level);
    }

    @Override
    public void ult(RPG_character target) {
        if (target == null || this.hp <= 20) {
            return;
        }
        super.ult(target);
        if (hp > 20) {
            hp = hp - 20;
            target.hp = target.hp - this.damage * 2;
        } else {
            return;
        }
    }

    @Override
    public void levelup() {
        super.levelup();
        maxhp += 20;
        hp += 20;
        maxmp += 5;
        mp += 5;
        damage += 5;
        def += 0.5;
    }

    @Override
    public void equip(Item Itemchar) {
        if (Itemchar == null || this.Itemchar != null) {
            return;
        }
        if (Itemchar.getItemcode() == 2) {
            Itemchar.passive_skill();
        }
        super.equip(Itemchar);

    }
}


