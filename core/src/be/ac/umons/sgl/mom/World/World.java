package be.ac.umons.sgl.mom.World;


import be.ac.umons.sgl.mom.Dialog.Dialog;
import be.ac.umons.sgl.mom.Entities.*;
import be.ac.umons.sgl.mom.Maps.Maps;
import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.Utils.Constants;
import be.ac.umons.sgl.mom.gui.DialogBox;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.*;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.Random;


public class World  {

    protected Hero hero;

    protected Maps currentMap;

    protected MyGdxGame app;

    protected float delayEnnemy;

    public World(Hero hero, Maps currentMap, MyGdxGame app){
        this.hero = hero;
        hero.setDialogBox(new DialogBox(app, new Dialog()));
        this.currentMap = currentMap;
        this.app = app;
    }

    public void updateMap(float delta){
        if(delayEnnemy < 0){
            delayEnnemy = 0;
        }

        if(currentMap.getEnnemies().size() <= 12  && delayEnnemy == 0){

            // enemies spawn every 5 seconds with a limit of 12 enemies per map

            currentMap.getEnnemies().add(generateEnnemy());
        }
        delayEnnemy = delayEnnemy - delta;
        currentMap.update(delta);
        for(GraphicEnnemy ennemy : currentMap.getEnnemies()){
            collisionsDetect(ennemy);
        }
    }

    public void update(float delta){
        updateHero(delta);
        changeMap();
        updateFriends();
        updateEnnemies(delta);
        updateItems(delta);
    }

    public void updateHero(float delta){
        hero.update(delta, app.batch);
        collisionsDetect(hero);

        if(hero.getMobile().getCharact().getLevel() == 1) {
            if(hero.getMobile().getCurrentXPpoints() > hero.getMobile().getXPbar()) {
                double xpBar = hero.getMobile().getXPbar();
                hero.getMobile().getCharact().setLevel(hero.getMobile().getCharact().getLevel()+1);
                hero.getMobile().setCurrentXPpoints(hero.getMobile().getCurrentXPpoints()-xpBar);
                hero.setLevelFlag(true);
            }
        } else {
            if(hero.getMobile().getCurrentXPpoints() >= hero.getMobile().getXPbar()) {
                double xpBar = hero.getMobile().getXPbar();
                hero.getMobile().getCharact().setLevel(hero.getMobile().getCharact().getLevel()+1);
                hero.getMobile().setCurrentXPpoints(hero.getMobile().getCurrentXPpoints()-xpBar);
                hero.setLevelFlag(true);
            }
        }

        if(hero.getMobile().getCharact().getCurrentLife() <= 0) {
            hero.setDeathFlag(true);
        }
    }

    public void updateItems(float delta){
        for(int i = 0; i < currentMap.getItemsMaps().size(); i++){
            hero.collideWithItems(currentMap.getItemsMaps().get(i));
            if(hero.pickUpItem(currentMap.getItemsMaps().get(i))){
                currentMap.getItemsMaps().remove(currentMap.getItemsMaps().get(i));
                i--;
            }
        }
    }

    public void updateEnnemies(float delta) {
        for(int i = 0; i < currentMap.getEnnemies().size(); i++){


            currentMap.getEnnemies().get(i).shootHero(hero, app.batch);
            hero.shootEnnemy(currentMap.getEnnemies().get(i));
            currentMap.getEnnemies().get(i).becameAgressif(hero);
            hero.collideWithEnnemy(currentMap.getEnnemies().get(i), app.batch);
            currentMap.getEnnemies().get(i).agressifEnnemy(hero);
            afficheDamageEnemy(currentMap.getEnnemies().get(i), delta);
            currentMap.getEnnemies().get(i).agressifEnnemy(hero);

            BitmapFont enemyLevel = new BitmapFont();
            enemyLevel.setColor(Color.RED);
            enemyLevel.draw(app.batch, String.format("lv:"+"%d", currentMap.getEnnemies().get(i).getMobile().getCharact().getLevel()), currentMap.getEnnemies().get(i).getX(), currentMap.getEnnemies().get(i).getY() + 3* Constants.HEIGHT);

            BitmapFont enemyLife = new BitmapFont();
            enemyLife.setColor(Color.RED);
            enemyLife.draw(app.batch,String.format("life:"+"%.2f",currentMap.getEnnemies().get(i).getMobile().getCharact().getCurrentLife()), currentMap.getEnnemies().get(i).getX(), currentMap.getEnnemies().get(i).getY() + 2* Constants.HEIGHT);

            if(hero.getDelayShoot() < 0){
                hero.setDelayShoot(0);
                currentMap.getEnnemies().get(i).setDamage(0);
            }
            currentMap.getEnnemies().get(i).setDelayShoot(currentMap.getEnnemies().get(i).getDelayShoot() - delta);

            if(currentMap.getEnnemies().get(i).getDelayShoot() < 0){
                currentMap.getEnnemies().get(i).setDelayShoot(0);
            }

            if(currentMap.getEnnemies().get(i).getMobile().getCharact().getCurrentLife() <= 0){
                currentMap.getEnnemies().remove(currentMap.getEnnemies().get(i));
                i--;
            }
            if(i > -1) {

                double enemyX = currentMap.getEnnemies().get(i).getX();
                double enemyY = currentMap.getEnnemies().get(i).getY();

                double heroX = this.hero.getX();
                double heroY = this.hero.getY();

                double square1 = (enemyX - heroX) * (enemyX - heroX);
                double square2 = (enemyY - heroY) * (enemyY - heroY);

                if (Math.sqrt(square1 + square2) > 70 * 16) {
                    currentMap.getEnnemies().remove(currentMap.getEnnemies().get(i));
                }
            }
        }
    }

    public void updateFriends() {
        for (GraphicFriends friends : currentMap.getFriends()){
            hero.talkFriends(friends, app);
            hero.collideWithFriends(friends);
        }
        hero.getDialogBox().affiche();
    }





    public void changeMap() {
        for (Rectangle rectangle : currentMap.getChangeMap2()){
            if (Intersector.overlaps(rectangle, hero.collisionsRectangle())){
                String entree = currentMap.getChangeMap().get(rectangle);
                String lettre = entree.substring(entree.length()-1);

                currentMap = new Maps(entree.substring(0, entree.length() - 1));

                hero.setPosition(currentMap.getEntreMap().get(lettre).x, currentMap.getEntreMap().get(lettre).y);



            }
        }
    }

    public void collisionsDetect(LivingEntity entity) {
        for(Rectangle rectangle : currentMap.getCollisions()){
            if(Intersector.overlaps(rectangle, entity.collisionsRectangle())){
                entity.setPosition(entity.getOldPosX(), entity.getOldPosY());
            }
        }
    }

    public void afficheDamageEnemy(GraphicEnnemy ennemy, float delta) {
        if(ennemy.isMissedFlag() && hero.getDelayShoot() > 0) {
            BitmapFont font2 = new BitmapFont();
            font2.setColor(Color.GOLD);
            font2.draw(app.batch, "missed !", ennemy.getX()+16, ennemy.getY() + 2* Constants.HEIGHT);
            ennemy.setMissedFlag(false);
        }

        if(ennemy.getDamage() > 0 && hero.getDelayShoot() > 0){
            BitmapFont font2 = new BitmapFont();
            font2.setColor(Color.GOLD);
            font2.draw(app.batch, String.format("%.1f", -(ennemy.getDamage())), ennemy.getX()+16, ennemy.getY() + 2* Constants.HEIGHT);

        }
        hero.setDelayShoot(hero.getDelayShoot() - delta);
    }

    public GraphicFriends generateFirstQuestNPC() {

        // first quest
        // location of the npc: a room in ga.tmx

        Dialog dialog = new Dialog();
        dialog.getPhrase().add("Hello"+hero.getMobile().getName());
        dialog.getPhrase().add("Welcome to the first quest");
        dialog.getPhrase().add("I am the dean of the faculty");
        dialog.getPhrase().add("you have to show me your courage to enter this university");
        dialog.getPhrase().add("Eliminate 10 enemies to complete the quest");

        GraphicFriends npc = new GraphicFriends(9 * 16,14 * 16, new Friendly("npcFirstQuest", dialog));
        return npc;
    }

    public GraphicFriends generateSecondQuestNPC() {

        // second quest
        // location of the npc: a room in de_vinci.tmx

        Dialog dialog = new Dialog();
        dialog.getPhrase().add("Hello"+hero.getMobile().getName());
        dialog.getPhrase().add("I'm a teacher from the software engineering department");
        dialog.getPhrase().add("I need your help...");
        dialog.getPhrase().add("I lost my laptop");
        dialog.getPhrase().add("Can you find it and give it back to me ?");

        GraphicFriends npc = new GraphicFriends(7 * 16, 34 * 16, new Friendly("npcSecondQuest", dialog));
        return npc;
    }

    public GraphicFriends generateThirdQuestNPC() {

        // third quest
        // location of the npc: vesale.tmx

        Dialog dialog = new Dialog();
        dialog.getPhrase().add("Hello"+hero.getMobile().getName());
        dialog.getPhrase().add("I'm a math student in this university");
        dialog.getPhrase().add("I can easily eliminate 10 enemies without taking damages !");
        dialog.getPhrase().add("Can you do this too ?");
        dialog.getPhrase().add("show me if you can !");

        GraphicFriends npc = new GraphicFriends(124 * 16,122 * 16, new Friendly("npcThirdQuest", dialog));
        return npc;
    }

    public GraphicFriends generateFinalQuestNPC() {

        // final quest
        // location of the npc: penta.tmx

        Dialog dialog = new Dialog();
        dialog.getPhrase().add("Hello"+hero.getMobile().getName());
        dialog.getPhrase().add("I'm the data base teacher");
        dialog.getPhrase().add("I don't feel good, I need your help");
        dialog.getPhrase().add("i need a powerful health potion to restore my life");
        dialog.getPhrase().add("Can you bring a level 40 healing potion for me ?");

        GraphicFriends npc = new GraphicFriends(43 * 16,28 * 16, new Friendly("npcFinalQuest", dialog));
        return npc;
    }

    public GraphicEnnemy generateEnnemy(){

        Random random = new Random();
        float x = random.nextInt(currentMap.getCurrentMap().getProperties().get("width", Integer.class));
        float y = random.nextInt(currentMap.getCurrentMap().getProperties().get("height", Integer.class));

        ArrayList<PhysicalType> physicalTypes = new ArrayList<>();
        physicalTypes.add(PhysicalType.ATHLETIC);
        physicalTypes.add(PhysicalType.BEEFY);
        physicalTypes.add(PhysicalType.LAMBDA);
        physicalTypes.add(PhysicalType.LOSER);

        ArrayList<MagicalType> magicalSchools = new ArrayList<>();
        magicalSchools.add(MagicalType.ALGO);
        magicalSchools.add(MagicalType.BDD);
        magicalSchools.add(MagicalType.GL);
        magicalSchools.add(MagicalType.NETWORKS);
        magicalSchools.add(MagicalType.SECU);

        //Player p = player;
        int randomIndex = getRandomNumberInRange(0,3); // generating a random index for the physical trait

        int randomIndex2 = getRandomNumberInRange(0,4);

        int randomLevel = this.getRandomMobLevel(hero.getMobile()); // generating a random number depending on the player section

        GraphicEnnemy ennemy = new GraphicEnnemy(x*16, y*16, new Enemy(new Characteristic(new PhysicalTrait(physicalTypes.get(randomIndex)), new MagicalSchool(magicalSchools.get(randomIndex2)), randomLevel), "enemy"));

        for(Rectangle rectangle : currentMap.getCollisions()){
            if(Intersector.overlaps(rectangle, ennemy.collisionsRectangle()) || Intersector.overlaps(rectangle, hero.collisionsRectangle()) ){
                return generateEnnemy();
            }
        }

        delayEnnemy = 5;
        return ennemy;

    }

    private static int getRandomNumberInRange(int min, int max) {

        if (min >= max) {
            throw new IllegalArgumentException("max must be greater than min");
        }

        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }

    public int getRandomMobLevel(Player p) {
        if(p.getSection() == Bloc.BA1) {
            return getRandomNumberInRange(1,5);
        }
        if(p.getSection() == Bloc.BA2) {
            return getRandomNumberInRange(5,10);
        }
        if(p.getSection() == Bloc.BA3) {
            return getRandomNumberInRange(10,15);
        }
        if(p.getSection() == Bloc.MA1) {
            return getRandomNumberInRange(16,22);
        } else {
            return getRandomNumberInRange(22,40);
        }
    }


    public Hero getHero() {
        return hero;
    }

    public Maps getCurrentMap() {
        return currentMap;
    }

    public MyGdxGame getApp() {
        return app;
    }
}
