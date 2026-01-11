package be.ac.umons.sgl.mom.Entities;

import com.badlogic.gdx.math.Vector2;
import be.ac.umons.sgl.mom.mob.Mobile;

public abstract class Entity {

    protected Vector2 position = new Vector2();

    public Entity(float x, float y){
        this.position.x = x;
        this.position.y = y;

    }

    public float getX() {
        return position.x;
    }

    public float getY() {
        return position.y;
    }

    public void setPosition(float x, float y) {
        this.position.x = x;
        this.position.y = y;
    }
}
