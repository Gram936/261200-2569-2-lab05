public class wand extends RPG_Item{
    protected int Itemcode = 1;
    protected boolean passiveActive = false;
    public wand(double dam, double def, double hp, double mp){
        super(dam, def, hp, mp);
    }

    @Override
    public void passive_skill() {
        super.passive_skill();
        ItemMp *=2;
        passiveActive = true;
    }
    public void reset_passive() {
        if (passiveActive) {
            ItemMp /= 2;
            passiveActive = false;
        }
    }
    public int getItemcode(){
        return this.Itemcode;
    }

    @Override
    public void Itemskill() {
        super.Itemskill();
        System.out.println("ส่องแสง");
    }
}
