package com.mygdx.game.test;

import org.junit.*;
import org.mockito.Mockito;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.headless.HeadlessApplication; 
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.files.FileHandle;

public class GraphicTest {
	
	private static Application application; // application test
	
	// on initialise l'application pour pouvoir faire les tests avec 'headless backends'
	@BeforeClass
	public static void init() {
	    application = new HeadlessApplication(new ApplicationListener() {
			@Override public void create() {}
			@Override public void resize(int width, int height) {}
			@Override public void render() {} 
			@Override public void pause() {}
			@Override public void resume () {}
			@Override public void dispose () {}
		}); 
	    // on mock les methodes OpenGL 
		Gdx.gl20 = Mockito.mock(GL20.class);
		Gdx.gl = Gdx.gl20;
	}
	
	@Test
	public void test() {
		FileHandle testfile = Gdx.files.internal("file.txt");
		Assert.assertNotNull(testfile);
	}
	
	@AfterClass
	public static void cleanup() {
		// quand les tests sont termines
		application.exit();
		application = null;
	}
}
