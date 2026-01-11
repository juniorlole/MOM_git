package be.ac.umons.sgl.mom.SaveAndLoads;

import be.ac.umons.sgl.mom.World.World;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.PhysicalType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public class SaveAndLoad {

    public Preferences preferences;

    protected World world;

    public SaveAndLoad(World world){
        this.world = world;
        if(preferences == null){
            preferences = Gdx.app.getPreferences("allo");
        }
    }

    public void load(){
        world.getHero().setPosition(preferences.getFloat("posX Hero"), preferences.getFloat("posY Hero"));
        world.getHero().setOldPos(preferences.getFloat("oldPosX Hero"), preferences.getFloat("oldPosY Hero"));
        world.getHero().getMobile().setName(preferences.getString("Name Hero"));
        world.getHero().getMobile().setCurrentXPpoints(preferences.getFloat("Xp points"));
        world.getHero().getMobile().getCharact().setStrength(preferences.getFloat("Strenght Hero"));
        world.getHero().getMobile().getCharact().setAgility(preferences.getFloat("Agility Hero"));
        world.getHero().getMobile().getCharact().setDefense(preferences.getFloat("Defense Hero"));
        world.getHero().getMobile().getCharact().setIntelligence(preferences.getFloat("Intelligence Hero"));
        world.getHero().getMobile().getCharact().setCurrentLife(preferences.getFloat("currentlife Hero"));
        world.getHero().getMobile().getCharact().setLevel(preferences.getInteger("level Hero"));
        world.getHero().getMobile().setCurrentXPpoints(preferences.getFloat("Current XP"));
        world.getHero().getMobile().getCharact().getPhysicalTrait().setPhysicalType(PhysicalType.valueOf(preferences.getString("Physical Type")));
        world.getHero().getMobile().getCharact().getMagicalSchool().setMagicalType(MagicalType.valueOf("Magical Type"));

    }

    public void save(){
        preferences.putFloat("posX", world.getHero().getX());
        preferences.putFloat("posY", world.getHero().getY());
        preferences.putFloat("oldPosX Hero", world.getHero().getOldPosX());
        preferences.putFloat("oldPosY Hero", world.getHero().getOldPosY());
        //preferences.putString("Orientation hero", world.getHero().getOrientation().toString());
        //preferences.putFloat("DelayShoot Hero", (float) world.getHero().getDelayShoot());
        preferences.putString("Name Hero", world.getHero().getMobile().getName());
        preferences.putFloat("Xp points", (float) world.getHero().getMobile().getCurrentXPpoints());
        preferences.putFloat("Strenght Hero", (float) world.getHero().getMobile().getCharact().getStrength());
        preferences.putFloat("Agility Hero", (float) world.getHero().getMobile().getCharact().getAgility());
        preferences.putFloat("Defense Hero", (float) world.getHero().getMobile().getCharact().getDefense());
        preferences.putFloat("Intelligence Hero", (float) world.getHero().getMobile().getCharact().getIntelligence());
        preferences.putFloat("currentlife Hero", (float) world.getHero().getMobile().getCharact().getCurrentLife());
        preferences.putInteger("level Hero", world.getHero().getMobile().getCharact().getLevel());
        preferences.putFloat("Current XP", (float) world.getHero().getMobile().getCurrentXPpoints());
        preferences.putString("Physical Type", world.getHero().getMobile().getCharact().getPhysicalTrait().getPhysicalType().toString());
        preferences.getString("Magical Type",world.getHero().getMobile().getCharact().getMagicalSchool().getMagicalType().toString());
        preferences.flush();





    }

}
