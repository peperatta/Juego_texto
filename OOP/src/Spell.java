public class Spell {
    public String name;
    private int cost;
    public int type;
    public int effect;
    private String _type;

    public Spell(String name, int type, int effect, int cost){
        this.name = name;
        this.type = type;
        this.effect=type;
        this.cost=cost;
        switch(type){
            case 1-> this._type = "hp";
            case 2-> this._type= "damage (in combat)";
            case 3-> this._type= "$";
        }

    }

    public String useSpell(Monster m, Player p){
        String type="";
        if(this.type== 1){
            System.out.println("Spell casted!, +"+this.effect+" hp");
            int _hp =p.getHp()+this.effect;
            p.addHealth(_hp);
            p.useMagic(this.cost);
            System.out.println("-"+this.cost+" magic points");
            System.out.println("******************************");
        }
        else if(this.type == 2){
            int attack = this.effect+p.getDanger();
            int _hp =m.getHp()-attack;
            m.changeLife(_hp);
            p.useMagic(this.cost);
            System.out.println("Spell casted!, "+m.name+" recieves "+attack+" damage");
            System.out.println("-"+this.cost+" magic points");
            System.out.println("******************************");
        }
        else if(this.type==3){
            int _money = p.getMoney()+this.effect;
            System.out.println("Spell casted!, +$"+this.effect);
            p.changeMoney(_money);
            p.useMagic(this.cost);
            System.out.println("-"+this.cost+" magic points");
            System.out.println("******************************");
        }
        return type;
    }

    public int getCost(){
        return cost;
    }

}
