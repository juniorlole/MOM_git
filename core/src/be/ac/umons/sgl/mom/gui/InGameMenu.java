package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.SaveAndLoads.SaveAndLoad;
import be.ac.umons.sgl.mom.World.World;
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

public class InGameMenu extends AbstractScreen{

    protected InGameScreen game;

    protected Stage stage;
    protected ScalingViewport viewport;
    protected Window inGameMenu;

    protected TextButton continueButton;
    protected TextButton saveButton;
    protected TextButton backButton;
    protected TextButton exitButton;

    protected Table table;

    protected World world;

    public InGameMenu(final MyGdxGame app, final World world, final InGameScreen game){
        super(app);

        this.game = game;
        this.world = world;

        viewport = new ScalingViewport(Scaling.stretch, 496, 272, new OrthographicCamera());
        stage = new Stage(viewport, app.batch);


        table = new Table();
        table.center();
        table.setFillParent(true);

        continueButton = new TextButton("Continue",skin);
        saveButton = new TextButton("Save",skin);
        backButton = new TextButton("Go back to the menu",skin);
        exitButton = new TextButton("Exit",skin);


        continueButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.setPaused(false);
                stage.clear();
            }
        });

        saveButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Preferences pref = Gdx.app.getPreferences("Hey");
                pref.putFloat("posX",world.getHero().getX());
                pref.putFloat("posY",world.getHero().getY());
                pref.putString("Name Hero", world.getHero().getMobile().getName());
                pref.putFloat("Xp points", (float) world.getHero().getMobile().getCurrentXPpoints());
                pref.putFloat("Strenght Hero", (float) world.getHero().getMobile().getCharact().getStrength());
                pref.putFloat("Agility Hero", (float) world.getHero().getMobile().getCharact().getAgility());
                pref.putFloat("Defense Hero", (float) world.getHero().getMobile().getCharact().getDefense());
                pref.putFloat("Intelligence Hero", (float) world.getHero().getMobile().getCharact().getIntelligence());
                pref.putFloat("currentlife Hero", (float) world.getHero().getMobile().getCharact().getCurrentLife());
                pref.putInteger("level Hero", world.getHero().getMobile().getCharact().getLevel());
                pref.putString("CurrentMap", world.getCurrentMap().getMapName());
                pref.putFloat("Current XP", (float) world.getHero().getMobile().getCurrentXPpoints());
                pref.putString("Physical Type", world.getHero().getMobile().getCharact().getPhysicalTrait().getPhysicalType().toString());
                pref.getString("Magical Type",world.getHero().getMobile().getCharact().getMagicalSchool().getMagicalType().toString());
                pref.flush();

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

        inGameMenu = new Window("MENU", skin);
        inGameMenu.setMovable(false);
        inGameMenu.padTop(20);
        inGameMenu.add(continueButton).row();
        inGameMenu.add(saveButton).row();
        inGameMenu.add(backButton).row();
        inGameMenu.add(exitButton).row();
        inGameMenu.pack();

        table.add(inGameMenu);
    }

    public void draw(){
        if(Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)){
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
