package be.ac.umons.sgl.mom.gui;

import com.badlogic.gdx.Gdx;

import be.ac.umons.sgl.mom.MyGdxGame;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

public class InformationsMenu extends AbstractScreen {

    protected Table table;

    protected Label label1;
    protected Label label2;
    protected Label label3;
    protected Label label4;
    protected Label label5;
    protected Label label6;
    protected Label label7;
    protected Label label8;
    protected Label label9;

    protected Button goBack;


    public InformationsMenu(final MyGdxGame app) {
        super(app);
        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = smallTextFont;
        Label.LabelStyle labelStyle = skin.get(Label.LabelStyle.class);
        labelStyle.font = smallTextFont;

        label1 = new Label("Welcome to Master of Mons !",labelStyle);
        label2 = new Label("This game has been developed by",labelStyle);
        label3 = new Label("Nicolas GOFFINET, Francois CALLENS, Ingrid FONDJA and Junior LOLE",labelStyle);
        label4 = new Label("and was produced as part of the software engineering course",labelStyle);
        label5 = new Label("at the University of UMONS.",labelStyle);
        label6 = new Label("In this game, you can visit the Nimy campus in a pixelated version.",labelStyle);
        label7 = new Label("In order to graduate and finish the game, you will have to finish the quests",labelStyle);
        label8 = new Label("and eliminate the enemies who will try to stop you.",labelStyle);
        label9 = new Label("We hope you will enjoy the game.",labelStyle);

        goBack = new TextButton("Go back", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(0, 0, 0, 0);
        table.add(label1).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label2).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label3).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label4).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label5).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label6).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label7).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label8).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(label9).fillY().uniform();
        table.row().pad(0, 0, 0, 0);
        table.add(goBack).fillX().fillY().uniform();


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
