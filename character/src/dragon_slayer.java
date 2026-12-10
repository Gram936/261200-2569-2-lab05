public class dragon_slayer extends RPG_Item{
    protected int Itemcode = 2;
    protected boolean passiveActive = false;
    public dragon_slayer(double dam, double def, double hp, double mp){
        super(dam, def, hp, mp);
    }
    /** เพิ่มความสามารถ ให้กับpassive skill Item ของ dragon sword
     *  requires: nothing
     *  returns:  nothing
     *  effects: ItemDam*2 ItemHp*2 และ passiveActive เปลี่ยนเป็น true
     */
    @Override
    public void passive_skill() {
        super.passive_skill();
        ItemDam *= 2;
        ItemHp *= 2;
        passiveActive = true;
    }
    /** การคืนค่าหลังจากมีการใช้passive skill Item ของ dragon slayer
     *  requires: nothing
     *  returns:  nothing
     *  effects: ItemDam/2 ItemHp/2 และ passiveActive เปลี่ยนเป็น false
     */
    public void reset_passive() {
        if (passiveActive) {
            ItemDam /= 2;
            ItemHp /=2;
            passiveActive = false;
        }
    }
    /** การดึงค่า Itemcode ของ dragon slayer
     *  requires: nothing
     *  returns:  int เป็นค่าของItemcode
     *  effects: nothing
     */
    @Override
    public int getItemcode() {
        return Itemcode;
    }
    /** การให้มันแสดงอะไรซักอย่างเพื่อเป็นแอคชั่นของItem dragon sword
     *  requires: nothing
     *  returns:  nothing
     *  effects: แสดงข้อความว่า "ตามหากลิ่นความมืด"
     */
    @Override
    public void Itemskill() {
        super.Itemskill();
        System.out.println("ตามหากลิ่นความมืด");
    }
}
