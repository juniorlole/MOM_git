package be.ac.umons.sgl.mom.gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

import be.ac.umons.sgl.mom.MyGdxGame;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;


public class SettingsMenu extends AbstractScreen {

    protected Table table;
    protected TextButton goBack;

    public SettingsMenu(final MyGdxGame app) {
        super(app);

        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = defaultFont;

        goBack = new TextButton("Go back", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(5, 0, 10, 0);
        table.add(goBack).fillX().uniform();

        goBack.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new MenuScreen(app));
            }
        });

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }
}
