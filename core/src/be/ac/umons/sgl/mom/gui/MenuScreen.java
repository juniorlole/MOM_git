package be.ac.umons.sgl.mom.gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import be.ac.umons.sgl.mom.MyGdxGame;

public class MenuScreen extends AbstractScreen {

    protected MyGdxGame app;

    protected Table table;
    protected TextButton play;
    protected TextButton settings;
    protected TextButton informations;
    protected TextButton exit;

    public MenuScreen(final MyGdxGame app) {
        super(app);
        this.app = app;
        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = defaultFont;

        play = new TextButton("Play", textButtonStyle);
        settings = new TextButton("Settings", textButtonStyle);
        informations = new TextButton("Informations", textButtonStyle);
        exit = new TextButton("Exit", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(10, 0, 10, 0);
        table.add(play).fillX().uniformX();
        table.row().pad(10, 0,10,0);
        table.add(settings).fillX().uniformX();
        table.row().pad(10,0,10,0);
        table.add(informations).fillX().uniformX();
        table.row().pad(10, 0, 10, 0);
        table.add(exit).fillX().uniformX();

        play.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new PlayMenuScreen(app));
            }
        });

        settings.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new SettingsMenu(app));
            }
        });

        informations.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new InformationsMenu(app));
            }
        });

        exit.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.dispose();
                Gdx.app.exit();
            }
        });
    }



    @Override
    public void show() {

        Gdx.input.setInputProcessor(stage);

    }
}
