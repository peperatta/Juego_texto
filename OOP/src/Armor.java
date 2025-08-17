public class Armor {
    public String name;
    private final int dBonus;
    private int value;

    public Armor(String name, int dBonus, int value){
        this.name = name;
        this.dBonus = dBonus;
        this.value = value;
    }
    //get
    public int getBonus(){
        return dBonus;
    }
    public int getValue(){
        return  value;
    }
}
