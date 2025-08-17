public class Weapon {
    public String name;
    private final int dangerAdded;
    public String sound;
    private int value;

    public Weapon(String name, int dangerAdded, String sound, int value){
        this.name = name;
        this.dangerAdded= dangerAdded;
        this.sound = sound;
        this.value = value;
    }
    //get
    public int getDangerAdded(){
        return dangerAdded;
    }
    public int getValue(){
        return value;
    }
}
