package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.Entities.Hero;
import be.ac.umons.sgl.mom.Maps.Maps;
import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.World.World;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.Characteristic;
import be.ac.umons.sgl.mom.mob.PhysicalTrait;
import be.ac.umons.sgl.mom.mob.PhysicalType;
import be.ac.umons.sgl.mom.mob.Player;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Window;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

public class DeathScreen extends AbstractScreen {

    protected InGameScreen game;

    protected Stage stage;
    protected ScalingViewport viewport;
    protected Window inGameMenu;

    protected TextButton loadSaveButton;
    protected TextButton backButton;
    protected TextButton exitButton;

    protected Table table;

    protected World world;

    public DeathScreen(final MyGdxGame app, final World world, final InGameScreen game){
        super(app);

        this.game = game;
        this.world = world;

        viewport = new ScalingViewport(Scaling.stretch, 496, 272, new OrthographicCamera());
        stage = new Stage(viewport, app.batch);


        table = new Table();
        table.center();
        table.setFillParent(true);

        loadSaveButton = new TextButton("load previous saved game",skin);
        backButton = new TextButton("Go back to the menu",skin);
        exitButton = new TextButton("Exit",skin);


        loadSaveButton.addListener(new ChangeListener() {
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


        backButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new MenuScreen(app));
            }
        });

        exitButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.dispose();
                Gdx.app.exit();
            }
        });

        inGameMenu = new Window("You died", skin);
        inGameMenu.setMovable(false);
        inGameMenu.padTop(20);
        inGameMenu.add(loadSaveButton).row();
        inGameMenu.add(backButton).row();
        inGameMenu.add(exitButton).row();
        inGameMenu.pack();

        table.add(inGameMenu);
    }

    public void draw(){
        if(world.getHero().isDeathFlag()){
            game.setPaused(true);
            stage.addActor(table);
            show();
        }
        stage.getViewport().apply();
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1/60f));
        stage.draw();

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }
}
