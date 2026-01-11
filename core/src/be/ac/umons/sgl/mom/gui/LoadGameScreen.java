package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.Entities.Hero;
import be.ac.umons.sgl.mom.Maps.Maps;
import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.World.World;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.*;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

public class LoadGameScreen extends AbstractScreen {

    protected Table table;
    protected TextButton continueButton;
    protected Button goBack;

    public LoadGameScreen(final MyGdxGame app) {
        super(app);

        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = defaultFont;

        goBack = new TextButton("Go back",textButtonStyle);
        continueButton = new TextButton("ContinueGame", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.add(continueButton).pad(10, 0, 10, 0);
        table.row().pad(10, 0, 10, 0);
        table.add(goBack).fillX().uniformX();

        goBack.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new PlayMenuScreen(app));
            }
        });

        continueButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                try {
                    Preferences preferences = Gdx.app.getPreferences("Hey");
                    Player player = new Player(new Characteristic(new PhysicalTrait(PhysicalType.valueOf(preferences.getString("Physical Type"))), new MagicalSchool(MagicalType.GL), preferences.getInteger("level Hero")), preferences.getString("Name Hero"));
                    player.setCurrentXPpoints(preferences.getFloat("Xp points"));
                    player.getCharact().setDefense(preferences.getFloat("Defense Hero"));
                    player.getCharact().setAgility(preferences.getFloat("Agility Hero"));
                    player.getCharact().setStrength(preferences.getFloat("Strenght Hero"));
                    player.getCharact().setIntelligence(preferences.getFloat("Intelligence Hero"));
                    player.getCharact().setCurrentLife(preferences.getFloat("currentlife Hero"));
                    player.setCurrentXPpoints(preferences.getFloat("Current XP"));
                    Maps maps = new Maps(preferences.getString("CurrentMap"));
                    Hero hero = new Hero(preferences.getFloat("posX"), preferences.getFloat("posY"), player);
                    InGameScreen screen = new InGameScreen(app, new World(hero, maps, app));
                    preferences.clear();
                    app.switchScreen(screen);
                } catch(Exception e) {

                }
            }
        });

    }

    @Override
    public void show() {

    }
}
