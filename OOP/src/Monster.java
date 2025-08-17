import java.util.Random;

public class Monster {
    private int hp;
    private final int danger;
    public String name;
    private boolean isalive;

    //Constructor
    public Monster(int hp, int danger, String name){
        this.hp = hp;
        this.danger = danger;
        this.name = name;
        this.isalive = true;
    }

    //Metodos
    void restHp(int damage){
        this.hp -= damage;
    }
    int hurt(){
        return danger;
    }
    String birth(){
        Random random = new Random();
        int dialogo= random.nextInt(1,3);
        String texto = "";
        switch(dialogo){
            case 1 -> texto = "         ROOOAAAAAAAR";
            case 2 -> texto = "         GRRRRRRRRRRR";
            case 3 -> texto = "         MIAUUUUUUUUU";
        }
        return texto;
    }
    void changeLife(int newLife){
        this.hp = newLife;
    }

    //Gets
    int getHp(){
        return hp;
    }
    int getDanger(){
        return danger;
    }
}
