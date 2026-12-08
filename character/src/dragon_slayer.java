public class dragon_slayer extends RPG_Item{
    protected int Itemcode = 2;
    protected boolean passiveActive = false;
    public dragon_slayer(double dam, double def, double hp, double mp){
        super(dam, def, hp, mp);
    }

    @Override
    public void passive_skill() {
        super.passive_skill();
        ItemDam *= 2;
        ItemHp *= 2;
        passiveActive = true;
    }
    public void reset_passive() {
        if (passiveActive) {
            ItemDam /= 2;
            ItemHp /=2;
            passiveActive = false;
        }
    }

    @Override
    public int getItemcode() {
        return Itemcode;
    }

    @Override
    public void Itemskill() {
        super.Itemskill();
        System.out.println("ตามหากลิ่นความมืด");
    }
}
