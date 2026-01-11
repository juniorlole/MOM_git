package com.mygdx.game.test;

import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.*;
import org.junit.Assert;
import org.junit.Test;

public class MobileTest {

    @Test
    public void hit1() {
        PhysicalTrait p1 = new PhysicalTrait(PhysicalType.ATHLETIC);
        Characteristic c1 = new Characteristic(p1,1);
        Player pc = new Player(c1,"Francois");

        PhysicalTrait p2 = new PhysicalTrait(PhysicalType.BEEFY);
        Characteristic c2 = new Characteristic(p2,1);
        Enemy npc = new Enemy(c2,"Guillaume");

        WeaponItem wp = new WeaponItem("sabre laser", 1);
        this.displayLife(pc);
        this.displayLife(npc);
        pc.hitFromPC(npc,wp);
        this.displayLife(pc);
        this.displayLife(npc);
        pc.hitFromPC(npc,wp);
        this.displayLife(pc);
        this.displayLife(npc);
    }

    public void displayLife(Mobile a) {
        System.out.println(a.getCharact().getCurrentLife()+"/"+a.getCharact().getMaxLife());
    }

    public void showEnemyStat(Enemy mob) {
        System.out.println("player: ");
        System.out.println("name: "+mob.getName());
       // System.out.println("bag: "+mob.getBag());
       // System.out.println("mood: "+mob.getCharact().getMood().getMoodType());
        System.out.println("physical trait: "+mob.getCharact().getPhysicalTrait().getPhysicalType());
        System.out.println("level: "+mob.getCharact().getLevel());
        System.out.println("");
        System.out.println("max life: "+mob.getCharact().getMaxLife());
        System.out.println("current life: "+mob.getCharact().getCurrentLife());
        System.out.println("");
        System.out.println("strength: "+mob.getCharact().getStrength());
        System.out.println("agility: "+mob.getCharact().getAgility());
        System.out.println("defense: "+mob.getCharact().getDefense());
        System.out.println("");
        System.out.println("cooldown: "+mob.getCharact().getCoolDown());
        System.out.println("dodge: "+mob.getCharact().getDodge());
        System.out.println("speed: "+mob.getCharact().getSpeed());
        System.out.println("");
        System.out.println("intelligence: "+mob.getCharact().getIntelligence());
        //System.out.println("magical school: "+mob.getCharact().getMagicalSchool().getMagicalType());
        System.out.println("current effect "+mob.getCurrentEffect());
        System.out.println("MP max: "+mob.getCharact().getMPmax());
        System.out.println("current MP: "+mob.getCharact().getCurrentMP());
        System.out.println("MP regen: "+mob.getCharact().getMPregen());
    }

    public void showPlayerStat(Player mob) {
        System.out.println("enemy: ");
        System.out.println("name: "+mob.getName());
        System.out.println("bag: "+mob.getBag());
        System.out.println("physical trait: "+mob.getCharact().getPhysicalTrait().getPhysicalType());
        System.out.println("level: "+mob.getCharact().getLevel());
        System.out.println("");
        System.out.println("max life: "+mob.getCharact().getMaxLife());
        System.out.println("current life: "+mob.getCharact().getCurrentLife());
        System.out.println("");
        System.out.println("strength: "+mob.getCharact().getStrength());
        System.out.println("agility: "+mob.getCharact().getAgility());
        System.out.println("defense: "+mob.getCharact().getDefense());
        System.out.println("");
        System.out.println("cooldown: "+mob.getCharact().getCoolDown());
        System.out.println("dodge: "+mob.getCharact().getDodge());
        System.out.println("speed: "+mob.getCharact().getSpeed());
        System.out.println("");
        System.out.println("intelligence: "+mob.getCharact().getIntelligence());
        //System.out.println("magical school: "+mob.getCharact().getMagicalSchool().getMagicalType());
        System.out.println("current effect "+mob.getCurrentEffect());
        System.out.println("MP max: "+mob.getCharact().getMPmax());
        System.out.println("current MP: "+mob.getCharact().getCurrentMP());
        System.out.println("MP regen: "+mob.getCharact().getMPregen());
    }
}
