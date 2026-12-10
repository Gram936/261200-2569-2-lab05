public class wand extends RPG_Item{
    protected int Itemcode = 1;
    protected boolean passiveActive = false;
    public wand(double dam, double def, double hp, double mp){
        super(dam, def, hp, mp);
    }
    /** เพิ่มความสามารถ ให้กับpassive skill Item ของ wand
     *  requires: nothing
     *  returns:  nothing
     *  effects: ItemMp*2 และ passiveActive เปลี่ยนเป็น true
     */
    @Override
    public void passive_skill() {
        super.passive_skill();
        ItemMp *=2;
        passiveActive = true;
    }
    /** การคืนค่าหลังจากมีการใช้passive skill Item ของ wand
     *  requires: nothing
     *  returns:  nothing
     *  effects: ItemMp/2 และ passiveActive เปลี่ยนเป็น false
     */
    public void reset_passive() {
        if (passiveActive) {
            ItemMp /= 2;
            passiveActive = false;
        }
    }
    /** การดึงค่า Itemcode ของ wand
     *  requires: nothing
     *  returns:  int เป็นค่าของItemcode
     *  effects: nothing
     */
    public int getItemcode(){
        return this.Itemcode;
    }
    /** การให้มันแสดงอะไรซักอย่างเพื่อเป็นแอคชั่นของItem wand
     *  requires: nothing
     *  returns:  nothing
     *  effects: แสดงข้อความ ่า "ส่องแสง"
     */
    @Override
    public void Itemskill() {
        super.Itemskill();
        System.out.println("ส่องแสง");
    }
}
