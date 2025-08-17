public class Potion {
    public String name;
    public String type;
    public int effect;
    public int value;

    //Constructor
    Potion(String name, String type, int effect, int value){
        this.name =name;
        this.type = type;
        this.effect =effect;
        this.value=value;
    }
    public void use(){
        System.out.println("You used a"+this.type+" potion");
    }
    public int getValue(){
        return value;
    }
}
