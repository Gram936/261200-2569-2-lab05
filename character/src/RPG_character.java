public class RPG_character implements Character{
    protected  double maxhp;
    protected double hp;
    protected double def;
    protected  double damage;
    protected  double mp;
    protected  double maxmp;
    protected  int level = 1;
    protected  boolean gurdNow = false;
    protected  boolean haveAura1000 = false;
    protected  Item Itemchar;

         public RPG_character(double hp, double def, double mp, int level){
             maxhp = hp;
             this.hp = hp;
             this.def = def;
             maxmp = mp;
             this.mp = mp;
             this.level = level;
         }


    /** ทำการโจมตีเป้าหมาย
     *  requires: ตัวที่ต้องการโจมตี ที่มีtypeเป็นRPG_character
     *  returns:  noting
     *  effects: ลดhpของเป้าหมาย ถ้า gurd อยู่ความเสียหายลดลงครึ่งหนึ่ง และปิดgurd
     */

    public void attack(RPG_character target){
             if (target == null) {
                 return;
             }
             if(target.gurdNow ){
                 if(damage/2 <= target.def) {
                     return;
                 }else {
                     target.hp = target.hp - damage / 2;
                 }
                 target.gurdNow = false;
             }else{
                 if(damage <= target.def) {
                     return;
                 }else {
                     target.hp = target.hp - damage;
                 }
             }
         }
    /** เปิดโหมดgurd
     *  requires: nothing
     *  returns:  noting
     *  effects: เปิดโหมดเgurdอยู่
     */
         public void gurd(){
             gurdNow = true;
         }
    /** ทำการใช้ultimate
     *  requires: ตัวที่ต้องการใช้ult ใส่ โดยต้องมี type RPG_character
     *  returns:  noting
     *  effects: ัวที่ต้องการใช้ult ใส่ haveAura1000 = true;
     */
         public void ult(RPG_character target){

                 target.haveAura1000 = true;
         }
    /** ทำการใช้สวมใส่Item ให้กับตัวละครนั้น
     *  requires: ต้องใัส่ ของที่มีtypeเป็น Itemเท่านั้น
     *  returns:  noting
     *  effects: ัทำการบวกสเต็ทต่างๆของItemเข้าไปในตัวละคร
     */
         public void equip(Item Itemchar){
             if(Itemchar == null || this.Itemchar != null){
                 return;
             }else {
                 this.Itemchar = Itemchar;
                 maxhp = maxhp + Itemchar.getHp();
                 hp = hp + Itemchar.getHp();
                 maxmp = maxmp + Itemchar.getMp();
                 mp = mp + Itemchar.getMp();
                 def = def + Itemchar.getDef();
                 damage = damage + Itemchar.getDam();
             }
         }
    /** ทำการใถอดItem ให้กับตัวละครนั้น
     *  requires: nothing
     *  returns:  noting
     *  effects: คืนค่าสถาณะทั้งหมดที่ได้จากItem และ reset passive skillของอาวุธด้วย
     */
        public void unequip(){
            if(this.Itemchar == null){
                return;
            }else {
                maxhp = maxhp - Itemchar.getHp();
                hp = hp - Itemchar.getHp();
                maxmp = maxmp - Itemchar.getMp();
                mp = mp - Itemchar.getMp();
                def = def - Itemchar.getDef();
                damage = damage - Itemchar.getDam();
                Itemchar.reset_passive();
                this.Itemchar = null;
            }
        }
    /** ให้ตัวละครเลเวลอัพ
     *  requires: nothing
     *  returns:  noting
     *  effects: เลเวลตัวละคร+1
     */
        public void levelup(){
             this.level++;
        }

    /** โชสเต็ทของตัวละคร
     *  requires: nothing
     *  returns:  noting
     *  effects: แสดงค่าสเต็ทต่างๆของตัวละคร โดยแสดงค่า hp mp level damage defense Guard Equipment Aura
     */
             public void getStatus() {
                 System.out.println("===== CHARACTER STATUS =====");
                 System.out.println("Level: " + level);
                 System.out.println("HP: " + hp + " / " + maxhp);
                 System.out.println("MP: " + mp + " / " + maxmp);
                 System.out.println("Damage: " + damage);
                 System.out.println("Defense: " + def);
                 System.out.println("Guard: " + (gurdNow ? "Active" : "Inactive"));
                 System.out.println("Aura: " + (haveAura1000 ? "Active" : "Inactive"));
                 System.out.println("Equipment: " + (Itemchar == null ? "None" : Itemchar));
                 System.out.println("============================");

              }
}
