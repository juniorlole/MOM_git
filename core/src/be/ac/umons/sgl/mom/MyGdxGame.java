package be.ac.umons.sgl.mom;


import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import be.ac.umons.sgl.mom.gui.AbstractScreen;
import be.ac.umons.sgl.mom.gui.MenuScreen;


public class MyGdxGame extends Game {


	public SpriteBatch batch;


	protected MenuScreen menuScreen;



	@Override
	public void create () {

		menuScreen = new MenuScreen(this);
		this.setScreen(menuScreen);
		batch = new SpriteBatch();
	}

	@Override
	public void render () {
		super.render();

	}

	@Override
	public void dispose () {
		super.dispose();


	}

	public void switchScreen(AbstractScreen screen){

		this.setScreen(screen);

	}


}
