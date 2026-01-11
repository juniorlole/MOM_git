package be.ac.umons.sgl.mom.Entities;

import be.ac.umons.sgl.mom.mob.Enemy;
import be.ac.umons.sgl.mom.mob.Friendly;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class GraphicFriends extends LivingEntity {

    //Width of the hero
    static float WIDTH;

    //Width of the hero
    static float HEIGHT;

    protected Friendly mobile;

    public GraphicFriends(float x, float y, Friendly mobile){
        super(x, y);

        this.mobile = mobile;

        texture = new Texture(Gdx.files.internal("Sprites/pnj.png"));

        textureRegion = TextureRegion.split(texture, 21, 27);

        currentFrame = textureRegion[0][0];

        WIDTH = textureRegion[0][1].getRegionWidth();
        HEIGHT = textureRegion[0][1].getRegionHeight();
    }

    public Rectangle friendsRectangleCollision(){

        return new Rectangle(position.x, position.y, WIDTH, HEIGHT);
    }

    public Rectangle friendsRectanglePlayer(){
        return new Rectangle(position.x - 16, position.y - 16, WIDTH+16, HEIGHT+16);
    }

    public Friendly getMobile() {
        return mobile;
    }
}
