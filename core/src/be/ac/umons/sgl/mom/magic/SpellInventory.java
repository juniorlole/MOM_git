package be.ac.umons.sgl.mom.magic;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class SpellInventory {

    private ArrayList<Spell> availableSpells;

    public SpellInventory() {
        availableSpells = new ArrayList<>();
    }

    public void addSpell(Spell spell) {
        if(availableSpells.size() != 4) {
            availableSpells.add(spell);
        }
    }

    public void deleteSpell(Spell spell) {
        if(availableSpells.contains(spell)) {
            availableSpells.remove(spell);
        }
    }

    public void setAvailableSpells(ArrayList<Spell> spellArrayList) {
        this.availableSpells = spellArrayList;
    }

    public ArrayList<Spell> getAvailableSpells() {
        return availableSpells;
    }
}
