public class berserker extends RPG_character {

    public berserker(double hp, double def, double mp, int level) {
        super(hp, def, mp, level);
    }
    /** หนดว่าอันติของแต่ละตัวควรเป็นยังไง
     *  requires: ตัวละครที่มี type RPG_character ที่ต้องการสาดอันติใส่
     *  returns:  nothing
     *  effects: ลดhp ของตัวละครที่ใช้อันติ และดาวเมจที่ทาเกจจะได้รับจากการจะเป็นสองเท่าของพลังโจมตีของตัวละคร
     */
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
    /** หนดว่าอาชีพberserkerควรบวกสเต็ทเท่าไหร่เมื่ออัพเลเวล
     *  requires: nothing
     *  returns:  nothing
     *  effects: เพิ่มค่าต่างๆของของตัวละคร hp mp damage def
     */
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
    /** เพิ่มการใช้passiveskill ของItem เมื่อสวมใส่
     *  requires: nothing
     *  returns:  nothing
     *  effects: ค่าสเต็ทต่างๆในItem เพิ่มขึ้นตามpassive skillของItemแล้วบวกสเต็ทตามที่เพิ่มให้กับตัวละคร
     */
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


