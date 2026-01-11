package be.ac.umons.sgl.mom.gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.Maps.Maps;

public class PlayMenuScreen extends AbstractScreen {

    protected Table table;
    protected TextButton newGame;
    protected TextButton loadGame;
    protected TextButton goBack;

    public PlayMenuScreen(final MyGdxGame app) {
        super(app);

        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = defaultFont;

        newGame = new TextButton("New Game", textButtonStyle);
        loadGame = new TextButton("Load Game", textButtonStyle);
        goBack = new TextButton("Go back", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(10, 0, 10, 0);
        table.add(newGame).fillX().uniformX();
        table.row().pad(10, 0,10,0);
        table.add(loadGame).fillX().uniformX();
        table.row().pad(10, 0, 10, 0);
        table.add(goBack).fillX().uniformX();

        newGame.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new NewGameMenuScreen(app));
            }
        });

        goBack.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new MenuScreen(app));
            }
        });

        loadGame.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new LoadGameScreen(app));
            }
        });

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }
}
