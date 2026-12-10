public class mage extends RPG_character{
    public mage(double hp, double def, double mp, int level){
        super(hp, def, mp, level);
    }
    /** หนดว่าอันติของแต่ละตัวควรเป็นยังไง
     *  requires: ตัวละครที่มี type RPG_character ที่ต้องการสาดอันติใส่
     *  returns:  nothing
     *  effects: mp ของตัวละครลดเหลือ 0 และ ตัวละครที่โดนอันติมี hp ที่ลดลงตามพลังโจมตี และมานาของmage
     */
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
    /** หนดว่าอาชีพmageควรบวกสเต็ทเท่าไหร่เมื่ออัพเลเวล
     *  requires: nothing
     *  returns:  nothing
     *  effects: เพิ่มค่าต่างๆของของตัวละคร hp mp damage def
     */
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
    /** เพิ่มการใช้passiveskill ของItem เมื่อสวมใส่
     *  requires: nothing
     *  returns:  nothing
     *  effects: ค่าสเต็ทต่างๆในItem เพิ่มขึ้นตามpassive skillของItem
     */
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
