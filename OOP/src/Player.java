public class Player {
    public String name;
    private int level;
    private int hp;
    private int danger;
    private int suerte;
    private int defense;
    public Weapon weapon;
    public Armor armor;
    private int money;
    private int magic;

    //Constructor
    public Player(String name, Weapon weapon, Armor armor){
        this.name = name;
        this.hp = 20;
        this.danger = 3;
        this.suerte = 1;
        this.weapon = weapon;
        this.level = 1;
        this.defense =3;
        this.money = 5;
        this.armor = armor;
        this.magic = 3;
    }
    //Metodos
    public void levelUp(){
        this.level += 1;
        this.danger += 1;
        this.suerte += 0.5;
        this.hp += 2;
    }
    public void changeWeapon(Weapon weapon){
        this.weapon = weapon;
    }
    public void changeLevel(int level){
        this.level = level;
    }
    public void changeMagic(int magic){
        this.magic = magic;
    }
    public void changeArmor(Armor armor){
        this.armor = armor;
    }
    public void changeHealth(int attack, int hp){
        System.out.print("You recieve "+attack+" damage");
        this.hp = hp;
    }
    public void changeHealth(int hp){
        this.hp = hp;
    }
    public void addHealth(int hp){
        this.hp = hp;
    }
    public void changeMoney(int money){
        this.money = money;
    }
    public void changeDanger(int danger){
        this.danger = danger;
    }
    public void changeLuck(int suerte){
        this.suerte = suerte;
    }
    public void upgradeLevel(){
        this.level +=1;
        this.magic +=2;
    }
    public void useMagic(int cost){
        this.magic -= cost;
    }
    public void upMagic(int add){
        this.magic += add;
    }
    //Gets
    public int getDanger(){
        return danger;
    }
    public int getHp(){
        return hp;
    }
    public int getDefense(){
        return defense;
    }
    public int getSuerte(){
        return suerte;
    }
    public int getLevel(){
        return level;
    }
    public int getMoney(){
        return money;
    }
    public int getMagic() {
        return magic;
    }

}
