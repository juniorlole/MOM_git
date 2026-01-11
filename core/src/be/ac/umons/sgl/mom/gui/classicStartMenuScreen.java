package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.Entities.Hero;
import be.ac.umons.sgl.mom.Maps.Maps;
import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.World.World;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.*;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Array;

import java.util.ArrayList;

public class classicStartMenuScreen extends AbstractScreen {

    protected Table table;

    protected Label physicalTraitLabel;
    protected Label nameLabel;

    protected SelectBox<String> physicalTrait;
    protected TextField name;

    protected TextButton startPlaying;
    protected TextButton goBack;

    public classicStartMenuScreen(final MyGdxGame app) {
        super(app);
        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = defaultFont;
        SelectBox.SelectBoxStyle selectBoxStyle = skin.get(SelectBox.SelectBoxStyle.class);
        TextField.TextFieldStyle textFieldStyle = skin.get(TextField.TextFieldStyle.class);
        Label.LabelStyle labelStyle = skin.get(Label.LabelStyle.class);

        startPlaying = new TextButton("Start playing", textButtonStyle);

        physicalTraitLabel = new Label("Physical trait: ",labelStyle);
        nameLabel = new Label("Name: ",labelStyle);

        physicalTrait = new SelectBox<>(selectBoxStyle);
        Array<String> items = new Array<>();
        items.add("Beefy");
        items.add("Athletic");
        items.add("Loser");
        items.add("Lambda");
        physicalTrait.setItems(items);

        name = new TextField("",textFieldStyle);

        goBack = new TextButton("Go back", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);


        table.row().pad(10, 0, 10, 0);
        table.add(physicalTraitLabel).fillX().uniform();
        table.add(physicalTrait).fillX().uniformX();
        table.row().pad(10, 0,10,0);
        table.add(nameLabel).fillX().uniform();
        table.add(name).fillX().uniformX();
        table.row().pad(10, 0, 10, 0);
        table.add(goBack).fillX().uniformX();
        table.add(startPlaying).fillX().uniformX();

        startPlaying.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Player newPlayer = buildPlayer();
                InGameScreen screen = new InGameScreen(app,new World(new Hero(58*16, 66*16, buildPlayer()), new Maps("clearTiled"), app));
                app.switchScreen(screen);
            }
        });

        goBack.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new NewGameMenuScreen(app));
            }
        });
    }

    protected Player buildPlayer() {

        String nameEntered = name.getText();
        String physicaltraitSelected = physicalTrait.getSelected();

        ArrayList<MagicalType> magicalSchools = new ArrayList<>();
        magicalSchools.add(MagicalType.ALGO);
        magicalSchools.add(MagicalType.BDD);
        magicalSchools.add(MagicalType.GL);
        magicalSchools.add(MagicalType.NETWORKS);
        magicalSchools.add(MagicalType.SECU);

        int randomIndex = getRandomNumberInRange(0,4);

        if(physicaltraitSelected.equals("Beefy")) {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.BEEFY);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),1),nameEntered);
            return newPlayer;
        }
        if(physicaltraitSelected.equals("Athletic")) {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.ATHLETIC);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),1),nameEntered);
            return newPlayer;
        }
        if(physicaltraitSelected.equals("Loser")) {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.LOSER);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),1),nameEntered);
            return newPlayer;
        } else {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.LAMBDA);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),1),nameEntered);
            return newPlayer;
        }
    }

    @Override
    public void show() {

    }
}
