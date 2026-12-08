public class mage extends RPG_character{
    public mage(double hp, double def, double mp, int level){
        super(hp, def, mp, level);
    }

    @Override
    public void ult(RPG_character target) {
        if (target == null || this.mp <= 0) {
            return;
        }
        super.ult(target);
        if(mp > 0) {
            target.hp = target.hp - (this.damage + this.mp);
            this.mp = 0;
        }else {
            return;
        }
    }

    @Override
    public void levelup() {
        super.levelup();
        maxhp += 10;
        hp +=10;
        maxmp += 10;
        mp += 10;
        damage += 5;
        def += 0.5;
    }
    @Override
    public void equip(Item Itemchar) {
        if (Itemchar == null || this.Itemchar != null) {
            return;
        }
        if (Itemchar.getItemcode() == 1) {
            Itemchar.passive_skill();
        }
        super.equip(Itemchar);

    }


}
