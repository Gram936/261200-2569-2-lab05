public class RPG_Item implements Item{
    protected double ItemDam;
    protected double  ItemDef;
    protected double ItemHp;
    protected double ItemMp;

       public RPG_Item(double dam, double def, double hp, double mp){
           ItemDam = dam;
           ItemDef = def;
           ItemHp = hp;
           ItemMp = mp;
       }

    /** ใช้งานpassive skill Item
     *  requires: nothing
     *  returns:  noting
     *  effects: nothing
     */
       public void  passive_skill(){
       }
    /** ใช้งาน skill Item
     *  requires: nothing
     *  returns:  noting
     *  effects: nothing
     */
       public void Itemskill(){
       }
    /** ใช้สำหรับดิ่งค่าความเสียหายของอาวุท
     *  requires: nothing
     *  returns:  ค่าสเต็ทความเสียหายของอาวุธ
     *  effects: nothing
     */
       public double getDam(){
           return this.ItemDam;
       }
    /** ใช้สำหรับดิ่งค่าป้องกันของอาวุธ
     *  requires: nothing
     *  returns:  ค่าสเต็ทพลังป้องกันของอาวุธ
     *  effects: nothing
     */
       public double getDef(){
           return this.ItemDef;
       }
    /** ใช้สำหรับดิ่งค่า hp ของอาวุธ
     *  requires: nothing
     *  returns:  ค่าสเต็ท hp ของอาวุธ
     *  effects: nothing
     */
        public double getHp() {
            return this.ItemHp;
        }
    /** ใช้สำหรับดิ่งค่าป mp ของอาวุธ
     *  requires: nothing
     *  returns:  ค่าสเต็ท hp ของอาวุธ
     *  effects: nothing
     */
        public double getMp(){
           return this.ItemMp;
        }
    /** ใช้สำหรับดิ่งค่า code ของอาวุธ
     *  requires: nothing
     *  returns:  0
     *  effects: nothing
     */
        public int getItemcode() {
            return 0;
        }
    /** ใช้สำหรับยกเลิกpassive skill และคืนค่าต่างๆของอาวุธให้กลับมาเป็นเหมือนเดิมหลังจากที่เพิ่มไป
     *  requires: nothing
     *  returns:  nothing
     *  effects: nothing
     */
        public void reset_passive() {
               return;
        }
}
