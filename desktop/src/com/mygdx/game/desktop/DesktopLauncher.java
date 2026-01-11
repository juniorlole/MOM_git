package com.mygdx.game.desktop;

import be.ac.umons.sgl.mom.MyGdxGame;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;


public class DesktopLauncher {
	@SuppressWarnings("static-access")
	public static void main (String[] arg) {
		LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
		config.title = "Master of Mons";
		config.width = 496;
		config.height = 272;
		config.addIcon("Sprites/sword_3.png", Files.FileType.Internal);
		new LwjglApplication(new MyGdxGame(), config);
	}
}
