public interface Item {
    double getHp();
    double getMp();
    double getDam();
    double getDef();
    void  passive_skill();
    void  Itemskill();
    int getItemcode();
    void reset_passive();
}
