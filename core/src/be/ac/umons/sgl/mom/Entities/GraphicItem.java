package be.ac.umons.sgl.mom.Entities;

import be.ac.umons.sgl.mom.Utils.Constants;
import be.ac.umons.sgl.mom.item.*;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;


public class GraphicItem extends Entity {
	protected GameItem item;

	protected Texture texture;


	public GraphicItem(float x, float y, GameItem itm) {
		super(x, y);
		item = itm;
		texture = new Texture(Gdx.files.internal("Sprites/"+item.getName()+".png"));
	}

	public void draw(SpriteBatch batch){
		batch.draw(texture, getX(), getY());
	}

	public Rectangle rectangleItem(){
		return new Rectangle(getX(), getY(), Constants.WIDTH, Constants.HEIGHT);
	}
	

	

}
