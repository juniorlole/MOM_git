package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.MyGdxGame;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

public class NewGameMenuScreen extends AbstractScreen {

    protected Table table;
    protected TextButton startingAdvancedGame;
    protected TextButton startingClassicGame;
    protected TextButton goBack;

    public NewGameMenuScreen(final MyGdxGame app) {
        super(app);
        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = moyenTextFont;

        startingAdvancedGame = new TextButton("Start a game with advanced settings", textButtonStyle);
        startingClassicGame = new TextButton("Start a game from the first level", textButtonStyle);
        goBack = new TextButton("Go back", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(10, 0, 10, 0);
        table.add(startingAdvancedGame).fillX().uniformX();
        table.row().pad(10, 0,10,0);
        table.add(startingClassicGame).fillX().uniformX();
        table.row().pad(10,0,10,0);
        table.add(goBack).fillX().uniformX();

        startingAdvancedGame.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new advancedGameMenuScreen(app));
            }
        });

        startingClassicGame.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new classicStartMenuScreen(app));
            }
        });

        goBack.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new PlayMenuScreen(app));
            }
        });
    }

    @Override
    public void show() {

    }
}
