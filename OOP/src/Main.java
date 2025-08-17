import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.File;

public class Main{
    //Variables globales
    static Random random = new Random();
    static ArrayList<Weapon> weapons = new ArrayList<>();
    static ArrayList<Armor> armors = new ArrayList<>();
    static ArrayList<Spell> spells = new ArrayList<>();
    static int slays = 0;
    static boolean running = true;

    //Funcion Principal
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Player p = loadPlayer(scanner);
        pausar(700);
        System.out.println();
        System.out.println("******************************");
        System.out.println("Welcome to the land of Cassia");
        System.out.println();
        pausar(2000);
        System.out.println("I am the king, Ronald");
        pausar(2000);
        System.out.println("An evil spirit came to our land and unleashed a horde of monsters");
        pausar(2000);
        System.out.println("Our best magicians brought you here to help us");
        pausar(2000);
        System.out.println("You, "+p.name+" are our only hope");
        pausar(2000);
        System.out.println("Go get stronger and come talk to me when you're ready");
        System.out.println("******************************");
        pausar(1000);
        while(running){
            pausar(2000);
            limpiarConsola();
            System.out.println("******************************");
            System.out.println("1. Explore");
            System.out.println("2. Check Your Stats ");
            System.out.println("3. Change Equipment ");
            System.out.println("4. Market");
            System.out.println("5. Check spells");
            System.out.println("6. Talk to the king");
            System.out.println("7. Leave and Save");
            System.out.println("******************************");
            System.out.print("What's your next move? ");
            int choice = scanner.nextInt();
            switch(choice){
                case 1 -> {
                    Monster m =crearMonstruo(random);
                    explore(m, p, scanner);
                }
                case 2 -> statCheck(p, scanner);
                case 3-> changeEquipment(p, scanner);
                case 4 -> store(p, scanner,random);
                case 5 -> spellCheck(p, scanner);
                case 6 -> kingTalk(p, scanner);
                case 7 -> {
                    System.out.println("Come back soon!");
                    running = false;
                    savePlayer(p);
                }

            }
        }
    }//No terminada

    //Final Fight
    static void finalFight(Player p, Scanner scanner){
        limpiarConsola();
        Monster m = new Monster(50,18,"Schattendorn");
        System.out.println("King Ronald: "+p.name+"...");
        pausar(2000);
        System.out.println("King Ronald: You are finally ready.");
        pausar(2000);
        System.out.println("King Ronald: Please be careful... ");pausar(3000);System.out.print("\n     Grrrghhh...  ");
        pausar(1500);System.out.print("whispers... ");pausar(1500);System.out.print("voices... ");
        pausar(1500);System.out.print("so many voices...");pausar(1500);
        System.out.println();
        System.out.print("     "+p.name+"... ");pausar(2000);System.out.print("so that's the name of the champion you brought me");pausar(3000);
        System.out.println();
        System.out.print("\nKind Ronald: I... ");pausar(1500);System.out.print("I am sorry "+p.name+"... ");pausar(1500);
        System.out.println("I had to do it");pausar(2000);
        System.out.print("\nKing Ronald: Great spirit of shadow... Schattendorn...");
        pausar(2000);
        System.out.println("\nKing Ronald: As promised... I have brought you a worthy soul.");
        pausar(1500);
        System.out.print("King Ronald: Every trial, ");
        pausar(2000);
        System.out.print("every monster, every scar... ");
        pausar(2000);
        System.out.println("was meant to season the flesh.");
        pausar(2000);
        System.out.print("\nKing Ronald: Now... feast. ");
        pausar(2000);
        System.out.print("Let their strength satisfy your ancient craving.");
        pausar(2000);
        System.out.println("\nKing Ronald: And may this cursed pact finally end.");
        pausar(3000);
        finalBattle(m,p,scanner);

    }
    static void finalBattle(Monster m, Player player,Scanner scanner){
        limpiarConsola();
        int defense = 0;
        pausar(1000);
        System.out.println("******************************");
        System.out.println("   The spirit approaches you  ");
        System.out.println("******************************");
        pausar(2000);
        System.out.println("       ¡The "+m.name +"!"      );
        pausar(1000);
        System.out.println(m.birth());
        pausar(500);
        while(m.getHp()>=1 && player.getHp()>=1){
            pausar(2000);
            System.out.println("******************************");
            System.out.println("1. Attack (Strength + weapon)");
            System.out.println("2. Defend (Defense)");
            System.out.println("3. Spells (Magic)");
            System.out.println("******************************");
            System.out.print("What's your next move? ");
            int choice =  scanner.nextInt();
            switch(choice){
                case 1 -> {
                    pausar(200);
                    int attack = (player.getDanger()+player.weapon.getDangerAdded());
                    int newLife = m.getHp()- attack;
                    m.changeLife(newLife);
                    pausar(500);
                    System.out.println(player.weapon.sound);
                    pausar(500);
                    System.out.println("The "+m.name+" recieves "+attack+" damage!");
                }
                case 2 ->{
                    pausar(200);
                    defense = player.getDefense();
                    System.out.println("The "+m.name+"'s next attack will hurt you less");
                }
                case 3->{
                    pausar(200);
                    spellUse(player, scanner, m);
                }
            }
            pausar(500);
            defense += player.armor.getBonus();
            int monsterAttack = m.getDanger() - defense;
            System.out.println(m.birth());
            pausar(500);
            int new_hp = player.getHp()-monsterAttack;
            player.changeHealth(monsterAttack, new_hp);
            pausar(500);
            System.out.print("   Your hp: "+player.getHp());
            defense=0;
            System.out.println();
            pausar(2000);
            limpiarConsola();
        }
        if(player.getHp()<=0){
            System.out.println("YOU SOUL WAS TAKEN");
            pausar(1000);
            System.out.println("Play not saved :(");
            running = false;
        }
        else{
            pausar(1000);
            slays ++;
            limpiarConsola();
            System.out.println("You slayed the "+m.name);
            System.out.println("******************************");
            pausar(500);
            int _money = player.getMoney() + 100;
            player.changeMoney(_money);
            System.out.println("+ $100");
            System.out.println("Well done...");
        }

    }//terminada

    //Acciones
    static void changeEquipment(Player p, Scanner scanner){
        limpiarConsola();
        System.out.println("1. Change Weapon");
        System.out.println("2. Change Armor");
        System.out.print("What would you like to change? ");
        int choice = scanner.nextInt();
        switch(choice){
            case 1-> changeWeapon(p, scanner);
            case 2-> changeArmor(p,scanner);
        }
    }
    static void kingTalk(Player p, Scanner scanner){
        switch (p.getLevel()){
            case 5,6 ->{
                System.out.print("\nI am proud of you");pausar(1500);System.out.print(" you are almost there");pausar(1500);
                System.out.println(" please... accept this gift");
                pausar(1000);
                System.out.println("A blade once wielded by a fallen champion, who perished defying the spirit's curse.");
                Weapon w = new Weapon("Cedrick's Sword",10,"Cedrick's spirit fights by your side", 100);
                weapons.add(w);
                pausar(2500);
                System.out.println("You can now equip "+w.name);
                p.upgradeLevel();
            }
            case 7,8,9->{
                System.out.print("\nI am proud of you. ");pausar(1500);System.out.print("You are almost there");pausar(1500);
                System.out.println("Please... accept this gift");
                pausar(1000);
                System.out.println("This armor once protected me in battles long forgotten.");
                Armor a = new Armor("Royal chain mail",10, 100);
                armors.add(a);
                pausar(1000);
                System.out.println("You can now wear "+a.name);
                p.upgradeLevel();
            }
            case 10,11,12,13,14,15->{
                finalFight(p, scanner);
                p.upgradeLevel();
            }
            default->{
                System.out.println("******************************");
                System.out.println(" You're not strong enough yet");
                System.out.println("******************************");
                pausar(1000);
            }
        }
    }
    static void explore(Monster m, Player player,Scanner scanner){
        limpiarConsola();
        int defense = 0;
        pausar(1000);
        System.out.println("******************************");
        System.out.println("There's something in the woods");
        System.out.println("******************************");
        pausar(2000);
        System.out.println("          A ¡"+m.name +"!");
        pausar(1000);
        System.out.println(m.birth());
        pausar(500);
        while(m.getHp()>=1 && player.getHp()>=1){
            pausar(2000);
            System.out.println("******************************");
            System.out.println("1. Attack (Strength + weapon)");
            System.out.println("2. Defend (Defense)");
            System.out.println("3. Spells (Magic)");
            System.out.println("4. Run (Luck)");
            System.out.println("******************************");
            System.out.print("What's your next move? ");
            int choice =  scanner.nextInt();
            switch(choice){
                case 1 -> {
                    pausar(200);
                    int attack = (player.getDanger()+player.weapon.getDangerAdded());
                    int newLife = m.getHp()- attack;
                    m.changeLife(newLife);
                    pausar(500);
                    System.out.println(player.weapon.sound);
                    pausar(500);
                    System.out.println("The "+m.name+" recieves "+attack+" damage!");
                }
                case 2 ->{
                    pausar(200);
                    defense = player.getDefense();
                    System.out.println("The "+m.name+"'s next attack will hurt you less");
                }
                case 3->{
                    pausar(200);
                    spellUse(player, scanner, m);
                }
                case 4 ->{
                    pausar(200);
                    if(player.getSuerte() >= 4){
                        System.out.println("You ran away!");
                    }
                    else{
                        System.out.println("Your escape failed");
                    }
                }
            }
            pausar(500);
            defense += player.armor.getBonus();
            int monsterAttack = m.getDanger() - defense;
            System.out.println(m.birth());
            pausar(500);
            int new_hp = player.getHp()-monsterAttack;
            player.changeHealth(monsterAttack, new_hp);
            pausar(500);
            System.out.print("   Your hp: "+player.getHp());
            defense=0;
            System.out.println();
            pausar(1000);
            limpiarConsola();
        }
        if(player.getHp()<=0){
            System.out.println("YOU DIED");
            running = false;
        }
        else{
            pausar(1000);
            slays ++;
            limpiarConsola();
            System.out.println("You slayed the "+m.name);
            System.out.println("******************************");
            pausar(500);
            int _money = player.getMoney() + 2;
            player.changeMoney(_money);
            System.out.println("+ $2");
            pausar(500);
            System.out.println();
            System.out.println("The monster dropped a chest!");
            Weapon weapon = crearCofre(random);
            pausar(1000);
            System.out.println("You found a "+weapon.name+" inside!");
            pausar(500);
            System.out.println("You'll be able to equip it soon");
            pausar(3000);
            levelCheck(player, random);
        }

    }//terminada
    static void statCheck(Player p, Scanner scanner){
        boolean inStats = false;
        do {
            limpiarConsola();
            System.out.println("******************************");
            System.out.println("Name: " + p.name);
            System.out.println("Level: " + p.getLevel());
            System.out.println("Hp: " + p.getHp());
            System.out.println("Strength: " + p.getDanger());
            System.out.println("Weapon: " + p.weapon.name + " (+" + p.weapon.getDangerAdded() + " damage)");
            System.out.println("Armor: " + p.armor.name + " (+" + p.armor.getBonus() + " defense)");
            System.out.println("Luck: " + p.getSuerte());
            System.out.println("Money: $" + p.getMoney());
            System.out.println("Slayed monsters: " + slays);
            pausar(1000);
            System.out.println("******************************");
            System.out.print("\nPress 1 to go back...");
            int input = scanner.nextInt();
            if (input ==1) {
                break;
            }
        }while(inStats);
    }//terminada
    static void changeWeapon(Player p, Scanner scanner){
        limpiarConsola();
        if (weapons.size() <=1){
            System.out.println("No other weapons available yet!");
            return;
        }
        System.out.println("Available weapons: ");
        for(int i = 0; i < weapons.size();i++){
            Weapon w = weapons.get(i);
            System.out.println((i+1)+". "+w.name+" (+"+w.getDangerAdded()+" damage)");
        }

        System.out.print("Select weapon by number: ");
        int choice = scanner.nextInt();

        if(choice < 1 || choice > weapons.size()){
            System.out.println("Invalid selection");
            return;
        }
        Weapon selected = weapons.get(choice - 1);

        if (selected.name.equals(p.weapon.name)) {
            System.out.println("You already have that weapon equipped.");
        } else {
            p.changeWeapon(selected); // metodo de la clase
            System.out.println("You equipped the " + selected.name + "!");
        }

    }//terminada
    static void changeArmor(Player p, Scanner scanner){
        limpiarConsola();
        if (armors.size() <=1){
            System.out.println("No other armors available yet!");
            return;
        }
        System.out.println("Available armors: ");
        for(int i = 0; i < armors.size();i++){
            Armor w = armors.get(i);
            System.out.println((i+1)+". "+w.name+" (+"+w.getBonus()+" defense)");
        }

        System.out.print("Select armor by number: ");
        int choice = scanner.nextInt();

        if(choice < 1 || choice > armors.size()){
            System.out.println("Invalid selection");
            return;
        }
        Armor selected = armors.get(choice - 1);

        if (selected.name.equals(p.armor.name)) {
            System.out.println("You already have that armor equipped.");
        } else {
            p.changeArmor(selected); // metodo de la clase
            System.out.println("You equipped " + selected.name + "!");
        }

    }//terminada

    //Tienda
    static void store(Player p,Scanner scanner, Random random){
        limpiarConsola();
        System.out.println("Welcome to the town market");
        System.out.println("1. Buy");
        System.out.println("2. Sell");
        System.out.print("What do you need: ");
        int choice =scanner.nextInt();
        System.out.println("******************************");
        if(choice ==1){
            buy(p, scanner, random);
        }
        else if(choice ==2){
            sell(p, scanner);
        }
        else{
            System.out.println("Invalid choice");
        }


    }
    static void buy(Player p, Scanner scanner,Random random){
        int rand = random.nextInt(1,4);
        System.out.println("Check out the items for today!");
        if (rand == 1){
            Weapon weapon1 = new Weapon("Red Sword", 4,"            SLAAAAAAAAASH!",5);
            System.out.println("1. "+weapon1.name+" (+"+weapon1.getDangerAdded()+" damage) for $"+weapon1.getValue());

            Armor armor1 = new Armor("Light Armor",2,7);
            System.out.println("2. "+armor1.name+" (+"+armor1.getBonus()+" defense) for $"+armor1.getValue());

            Potion potion1 = new Potion("Bone Potion", "Hp", 2, 3);
            System.out.println("3. "+potion1.name+" (+"+potion1.effect+" " +potion1.type+") for $"+potion1.getValue());

            Potion potion2 = new Potion("Steroid Potion", "Strength", 1, 4);
            System.out.println("4. "+potion2.name+" (+"+potion2.effect+" " +potion2.type+") for $"+potion2.getValue());
            System.out.println("5. Leave");
            System.out.println("******************************");
            System.out.println("Your money: "+p.getMoney());
            System.out.print("Choose the item you'd like to buy: ");
            int choice = scanner.nextInt();
            if(choice ==1 && p.getMoney() >= weapon1.getValue() ){
                weapons.add(weapon1);
                System.out.println("You can now equip "+weapon1.name);
                int _money = p.getMoney()-weapon1.getValue();
                p.changeMoney(_money);
            }
            else if(choice ==2 && p.getMoney() >= armor1.getValue() ){
                armors.add(armor1);
                System.out.println("You can now equip the "+armor1.name);
                int _money = p.getMoney()-armor1.getValue();
                p.changeMoney(_money);
            }
            else if(choice ==3 && p.getMoney() >= potion1.getValue() ){
                int _hp= p.getHp()+potion1.effect;
                p.addHealth(_hp);
                int _money = p.getMoney()-potion1.getValue();
                p.changeMoney(_money);
                System.out.print("+"+potion1.effect+" "+potion1.type);
                pausar(500);
                System.out.print("       - $"+potion1.getValue());
                System.out.println();
            }
            else if(choice ==4 && p.getMoney() >= potion2.getValue() ){
                int _danger = p.getDanger()+potion2.effect;
                p.changeDanger(_danger);
                int _money = p.getMoney()-potion2.getValue();
                p.changeMoney(_money);
                System.out.print("+"+potion2.effect+" "+potion2.type);
                pausar(500);
                System.out.print("       - $"+potion2.getValue());
                System.out.println();
            }
            else if(p.getMoney() <= potion2.getValue() ){
                System.out.println("You don't have enough money");
            }
            else if(choice ==5){
                System.out.println();
            }
            else{
                System.out.println("Invalid choice");
            }
        }
        if (rand == 2){
            Weapon weapon1 = new Weapon("Karol's Axe", 3,"            SLAAAAAAAAAAM!",4);
            System.out.println("1. "+weapon1.name+" (+"+weapon1.getDangerAdded()+" damage) for $"+weapon1.getValue());

            Armor armor1 = new Armor("Iron Plates",2,7);
            System.out.println("2. "+armor1.name+" (+"+armor1.getBonus()+" defense) for $"+armor1.getValue());

            Potion potion1 = new Potion("Bone Potion", "Hp", 2, 3);
            System.out.println("3. "+potion1.name+" (+"+potion1.effect+" "+potion1.type+") for $"+potion1.getValue());

            Potion potion2 = new Potion("Rabbit Potion", "Luck", 2, 7);
            System.out.println("4. "+potion2.name+" (+"+potion2.effect+" "+potion2.type+") for $"+potion2.getValue());
            System.out.println("5. Leave");
            System.out.println("******************************");
            System.out.println("Your money: "+p.getMoney());
            System.out.print("Choose the item you'd like to buy: ");
            int choice = scanner.nextInt();
            if(choice ==1 && p.getMoney() >= weapon1.getValue() ){
                weapons.add(weapon1);
                System.out.println("You can now equip "+weapon1.name);
                int _money = p.getMoney()-weapon1.getValue();
                p.changeMoney(_money);
            }
            else if(choice ==2 && p.getMoney() >= armor1.getValue() ){
                armors.add(armor1);
                System.out.println("You can now equip the "+armor1.name);
                int _money = p.getMoney()-armor1.getValue();
                p.changeMoney(_money);
            }
            else if(choice ==3 && p.getMoney() >= potion1.getValue() ){
                int _hp= p.getHp()+potion1.effect;
                p.addHealth(_hp);
                int _money = p.getMoney()-potion1.getValue();
                p.changeMoney(_money);
                System.out.print("+"+potion1.effect+" "+potion1.type);
                pausar(500);
                System.out.print("       - $"+potion1.getValue());
                System.out.println();
            }
            else if(choice ==4 && p.getMoney() >= potion2.getValue() ){
                int _suerte = p.getSuerte()+potion2.effect;
                p.changeLuck(_suerte);
                int _money = p.getMoney()-potion2.getValue();
                p.changeMoney(_money);
                System.out.print("+"+potion2.effect+" "+potion2.type);
                pausar(500);
                System.out.print("       - $"+potion2.getValue());
                System.out.println();
            }
            else if(p.getMoney() <= potion2.getValue() ){
                System.out.println("You don't have enough money");
            }
            else if(choice ==5){
                System.out.println();
            }
            else{
                System.out.println("Invalid choice");
            }
        }
        if (rand == 3){
            Weapon weapon1 = new Weapon("BloodGloves", 4,"            PUUUUUUUUUUNCH!",6);
            System.out.println("1. "+weapon1.name+" (+"+weapon1.getDangerAdded()+" damage) for $"+weapon1.getValue());

            Armor armor1 = new Armor("Iron Plates",2,7);
            System.out.println("2. "+armor1.name+" (+"+armor1.getBonus()+" defense) for $"+armor1.getValue());

            Potion potion1 = new Potion("Magic Potion", "Magic", 5, 3);
            System.out.println("3. "+potion1.name+" (+"+potion1.effect+" "+potion1.type+") for $"+potion1.getValue());

            Potion potion2 = new Potion("Rabbit Potion", "Luck", 2, 7);
            System.out.println("4. "+potion2.name+" (+"+potion2.effect+" "+potion2.type+") for $"+potion2.getValue());
            System.out.println("5. Leave");
            System.out.println("******************************");
            System.out.println("Your money: "+p.getMoney());
            System.out.print("Choose the item you'd like to buy: ");
            int choice = scanner.nextInt();
            if(choice ==1 && p.getMoney() >= weapon1.getValue() ){
                weapons.add(weapon1);
                System.out.println("You can now equip "+weapon1.name);
                int _money = p.getMoney()-weapon1.getValue();
                p.changeMoney(_money);
            }
            else if(choice ==2 && p.getMoney() >= armor1.getValue() ){
                armors.add(armor1);
                System.out.println("You can now equip the "+armor1.name);
                int _money = p.getMoney()-armor1.getValue();
                p.changeMoney(_money);
            }
            else if(choice ==3 && p.getMoney() >= potion1.getValue() ){
                int magic = potion1.effect;
                p.upMagic(magic);
                System.out.print("+"+potion1.effect+" "+potion1.type);
                pausar(500);
                System.out.print("       - $"+potion1.getValue());
                System.out.println();
            }
            else if(choice ==4 && p.getMoney() >= potion2.getValue() ){
                int _suerte = p.getSuerte()+potion2.effect;
                p.changeLuck(_suerte);
                int _money = p.getMoney()-potion2.getValue();
                p.changeMoney(_money);
                System.out.print("+"+potion2.effect+" "+potion2.type);
                pausar(500);
                System.out.print("       - $"+potion2.getValue());
                System.out.println();
            }
            else if(p.getMoney() <= potion2.getValue() ){
                System.out.println("You don't have enough money");
            }
            else if(choice ==5){
                System.out.println();
            }
            else{
                System.out.println("Invalid choice");
            }
        }

    }//terminada
    static void sell(Player p, Scanner scanner){
        System.out.println("Choose what to sell ");
        System.out.println("1. Weapons");
        System.out.println("2. Armors");
        System.out.println("3. Leave");
        int choice = scanner.nextInt();
        if(choice == 1){
            for(int i= 0; i<weapons.size(); i++){
                Weapon w=weapons.get(i);
                System.out.println(i+1+". "+w.name+" ("+w.getDangerAdded()+" damage), for $"+w.getValue());
            }
            System.out.print("Choose the number of the item you wan to sell: ");
            int selection = scanner.nextInt();
            if (selection < 1 || selection > weapons.size()) {
                System.out.println("Invalid selection.");
                return;
            }
            Weapon w = weapons.get(selection -1);
            int _money = p.getMoney() + w.getValue();
            p.changeMoney(_money);
            weapons.remove(selection -1);
            System.out.println("Item sold");

        }
        else if(choice ==2){
            for(int i = 0; i<armors.size(); i++){
                Armor a=armors.get(i);
                System.out.println(i+1+". "+a.name+" ("+a.getBonus()+" defense), for $"+a.getValue());
            }
            System.out.print("Choose the number of the item you wan to sell");
            int selection = scanner.nextInt();
            if (selection < 1 || selection > armors.size()) {
                System.out.println("Invalid selection.");
                return;
            }
            Armor a = armors.get(selection -1);
            int _money = p.getMoney() + a.getValue();
            p.changeMoney(_money);
            armors.remove(selection -1);
            System.out.println("Item sold");
        }
        else if(choice ==3){
            System.out.println();
        }
        else {
            System.out.println("Invalid option.");
        }

    }//terminada

    //Checkers
    static void spellCheck(Player p, Scanner scanner){
        limpiarConsola();
        System.out.println("******************************");
        boolean inSpells = true;
        while(inSpells){
            if(p.getLevel()<2){
                System.out.println("Why would you know any spells?");
                pausar(500);
                System.out.println("you're not a magician...");
                pausar(500);
            }
            else {
                System.out.println("Your spells: ");
                for(int i = 0; i< spells.size();i++){
                    Spell spell = spells.get(i);
                    System.out.println(i+1+". "+spell.name);
                }
            }
            System.out.println("******************************");
            System.out.print("\nPress 1 to go back...");
            int input = scanner.nextInt();
            if (input ==1) {
                break;
            }
        }
    }
    static void spellUse(Player p, Scanner scanner, Monster m){
        limpiarConsola();
        System.out.println("******************************");
        boolean inSpells = true;
        while(inSpells){
            if(spells.isEmpty()){
                System.out.println("Why would you know any spells?");
                pausar(500);
                System.out.println("you're not a magician...");
                pausar(500);
                System.out.println("******************************");
                inSpells= false;
            }
            else {
                System.out.println("Your spells: ");
                for(int i = 0; i< spells.size();i++){
                    Spell spell = spells.get(i);
                    System.out.println(i+1+". "+spell.name+" (for "+spell.getCost()+" magic points)");
                }
                System.out.println("******************************");
                System.out.print("\nChoose the spell you want to use: ");
                int choice = scanner.nextInt();
                inSpells= false;
                Spell used = spells.get(choice -1);
                inSpells= false;
                if(p.getMagic()>=used.getCost()){
                    used.useSpell(m, p);
                    System.out.println(p.getMagic()+" magic points remaining");
                }
                else{
                    System.out.println("Not enough magic points to use this spell");
                }
            }
        }
    }
    static void levelCheck(Player p, Random random){
        if(slays ==3){
            p.upgradeLevel();
            System.out.println();
            System.out.println("******************************");
            System.out.println("You have grown to level "+p.getLevel()+" congratulations!");
            System.out.println("******************************");
            slays = 0;
            System.out.println("Slays: 0");
            pausar(1000);
        }
        else{
            return;
        }
        if(p.getLevel()==2){
            int randSpell = random.nextInt(1,4);
            Spell spell = null;
            switch(randSpell){
                case 1 -> {
                    spell = new Spell("Cedrick's Grace",1,5,2);
                    spells.add(spell);
                }
                case 2 -> {
                    spell = new Spell("Infernal Bolt",2,10,2);
                    spells.add(spell);
                }
                case 3-> {
                    spell = new Spell("Spiritual Riches",3,5,4);
                    spells.add(spell);
                }
                default-> {break;}
            }
            System.out.println("You learn "+spell.name);
        }
        else if(p.getLevel()==3){
            int randSpell = random.nextInt(1,4);
            Spell spell2 = null;
            switch(randSpell){
                case 1 -> {
                    spell2 = new Spell("Gonzo's prayer",1,10,3);
                    spells.add(spell2);
                }
                case 2 -> {
                    spell2 = new Spell("Fire ball",2,15,3);
                    spells.add(spell2);
                }
                default-> {break;}
            }
            System.out.println("You learn "+spell2.name);
        }
        else if(p.getLevel()==4){
            Spell spell3=null;
            spell3 = new Spell("Momera (instant kill)",2,30,10);
            spells.add(spell3);
        }
    }

    //Creadores
    static Monster crearMonstruo(Random random){
        int numNombre = random.nextInt(1,4);
        String nombre = switch (numNombre) {
            case 1 -> "Finko";
            case 2 -> "Magic Pumpkin";
            case 3 -> "Giant Spider";
            default -> "";
        };

        return new Monster(random.nextInt(5, 11), random.nextInt(3, 6), nombre);
    }//terminada
    static Player crearJugador(Scanner scanner){
        System.out.print("Tell me your name traveler: ");
        String username = scanner.nextLine();
        Weapon puno = new Weapon("Fist", 0, "         Puuuuuuunch!",0);
        weapons.add(puno);     //añadir arma a la lista
        Armor clothes = new Armor("Leather Clothes", 1,2);
        armors.add(clothes);
        Player player = new Player(username, puno, clothes);
        return player;
    }//terminada
    static Weapon crearCofre(Random random){
        int spawner = random.nextInt(1,8);
        Weapon weapon = null;
        switch(spawner){
            case 1 -> weapon = new Weapon("Short Sword", 3, "         SLAAAAAAAAAASH!",4);
            case 2 -> weapon = new Weapon("Short Axe", 2, "         SLAAAAAAAAAASH!",3);
            case 3 -> weapon = new Weapon("Small Hammer", 2, "         CLAAAAAAAAAASH!", 3);
            case 4 -> weapon = new Weapon("Useless Spoon", 0, "         *skoooooook*",1);
            case 5 -> weapon = new Weapon("Broken Broomstick", 1, "         *pooooooonk*",2);
            case 6 -> weapon = new Weapon("Rotten Fish", 0, "         *puuuuuuunk*",1);
            case 7 -> weapon = new Weapon("Harmless Feather", 0, "         *skuuuuuuuk*",1);
            default -> weapon = new Weapon("Rusty Stick", 1, "         *booooooonk*",2);
        }
        weapons.add(weapon);
        return weapon;
    }

    //Consola
    public static void limpiarConsola() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    static void pausar(int ms){
        try {
            Thread.sleep(ms); // duerme 1 segundo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    } //terminada

    //Guardar y cargar
    public static void savePlayer(Player p) {
        try {
            PrintWriter writer = new PrintWriter("save.txt");
            writer.println(p.name);
            writer.println(p.getLevel());
            writer.println(p.getHp());
            writer.println(p.getDanger());
            writer.println(p.getSuerte());
            writer.println(p.getDefense());
            writer.println(p.getMoney());
            writer.println(p.getMagic());
            writer.println(p.weapon.name);
            writer.println(p.weapon.getDangerAdded());
            writer.println(p.weapon.sound);
            writer.println(p.weapon.getValue());
            writer.println(p.armor.name);
            writer.println(p.armor.getBonus());
            writer.println(p.armor.getValue());

            // ----- Guardar Slays -----
            writer.println(slays);

            // ----- Guardar Weapons -----
            writer.println(weapons.size());
            for (Weapon w : weapons) {
                writer.println(w.name);
                writer.println(w.getDangerAdded());
                writer.println(w.sound);
                writer.println(w.getValue());
            }

            // ----- Guardar Armors -----
            writer.println(armors.size());
            for (Armor a : armors) {
                writer.println(a.name);
                writer.println(a.getBonus());
                writer.println(a.getValue());
            }

            // ----- Guardar Spells -----
            writer.println(spells.size());
            for (Spell s : spells) {
                writer.println(s.name);
                writer.println(s.type);
                writer.println(s.effect);
                writer.println(s.getCost());
            }

            writer.close();  // ¡no olvides cerrar!
            System.out.println("Game saved.");
        } catch (IOException e) {
            System.out.println("Cannot save game: " + e.getMessage());
        }
    }
    public static Player loadPlayer(Scanner sc) {
        File file = new File("save.txt");

        if (!file.exists() || file.length() == 0) {
            System.out.println("No game saved, creating one...");
            return crearJugador(sc);
        }

        try (Scanner reader = new Scanner(file)) {
            String name = reader.nextLine();
            int level = Integer.parseInt(reader.nextLine());
            int hp = Integer.parseInt(reader.nextLine());
            int danger = Integer.parseInt(reader.nextLine());
            int suerte = Integer.parseInt(reader.nextLine());
            int defense = Integer.parseInt(reader.nextLine());
            int money = Integer.parseInt(reader.nextLine());
            int magic = Integer.parseInt(reader.nextLine());

            // Leer Weapon
            String weaponName = reader.nextLine();
            int weaponDanger = Integer.parseInt(reader.nextLine());
            String weaponSound = reader.nextLine();
            int weaponValue = Integer.parseInt(reader.nextLine());
            Weapon weapon = new Weapon(weaponName, weaponDanger, weaponSound, weaponValue);

            // Leer Armor
            String armorName = reader.nextLine();
            int armorBonus = Integer.parseInt(reader.nextLine());
            int armorValue = Integer.parseInt(reader.nextLine());
            Armor armor = new Armor(armorName, armorBonus, armorValue);

            // Crear jugador
            Player p = new Player(name, weapon, armor);
            p.changeHealth(hp);
            p.changeDanger(danger);
            p.changeLuck(suerte);
            p.changeMoney(money);
            p.changeLevel(level);
            p.changeMagic(magic);


            // ----- Leer Slays -----
            slays = Integer.parseInt(reader.nextLine());

            // ----- Leer Weapons -----
            weapons.clear();
            int weaponCount = Integer.parseInt(reader.nextLine());
            for (int i = 0; i < weaponCount; i++) {
                String wName = reader.nextLine();
                int wDanger = Integer.parseInt(reader.nextLine());
                String wSound = reader.nextLine();
                int wValue = Integer.parseInt(reader.nextLine());
                weapons.add(new Weapon(wName, wDanger, wSound, wValue));
            }

            // ----- Leer Armors -----
            armors.clear();
            int armorCount = Integer.parseInt(reader.nextLine());
            for (int i = 0; i < armorCount; i++) {
                String aName = reader.nextLine();
                int aBonus = Integer.parseInt(reader.nextLine());
                int aValue = Integer.parseInt(reader.nextLine());
                armors.add(new Armor(aName, aBonus, aValue));
            }

            // ----- Leer Spells -----
            spells.clear();
            int spellCount = Integer.parseInt(reader.nextLine());
            for (int i = 0; i < spellCount; i++) {
                String sName = reader.nextLine();
                int sType = Integer.parseInt(reader.nextLine());
                int sEffect = Integer.parseInt(reader.nextLine());
                int sCost = Integer.parseInt(reader.nextLine());
                spells.add(new Spell(sName, sType, sEffect, sCost));
            }

            System.out.println("Loaded Game Succesfully.");
            return p;
        } catch (Exception e) {
            System.out.println("Loading error, no saved game, creating new save state...");
            return crearJugador(sc);
        }
    }

}