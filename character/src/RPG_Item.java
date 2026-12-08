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

       public void  passive_skill(){
       }

       public void Itemskill(){
       }
       public double getDam(){
           return this.ItemDam;
       }
       public double getDef(){
           return this.ItemDef;
       }

        public double getHp() {
            return this.ItemHp;
        }
        public double getMp(){
           return this.ItemMp;
        }
        public int getItemcode() {
            return 0;
        }
        public void reset_passive() {
               return;
        }
}
