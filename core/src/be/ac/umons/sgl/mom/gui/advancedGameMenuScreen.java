package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.*;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Array;

import java.util.ArrayList;

public class advancedGameMenuScreen extends AbstractScreen {

    protected Table table;

    protected Label physicalTraitLabel;
    protected Label levelLabel;
    protected Label nameLabel;

    protected SelectBox<String> physicalTrait;
    protected TextField name;
    protected SelectBox<String> level;

    protected TextButton next;
    protected TextButton goBack;

    public advancedGameMenuScreen(final MyGdxGame app) {
        super(app);

        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = defaultFont;
        SelectBox.SelectBoxStyle selectBoxStyle = skin.get(SelectBox.SelectBoxStyle.class);
        TextField.TextFieldStyle textFieldStyle = skin.get(TextField.TextFieldStyle.class);
        Label.LabelStyle labelStyle = skin.get(Label.LabelStyle.class);

        physicalTraitLabel = new Label("Physical trait: ",labelStyle);
        levelLabel = new Label("Level: ",labelStyle);
        nameLabel = new Label("Name: ",labelStyle);

        physicalTraitLabel.setPosition(10,10);

        next = new TextButton("Next", textButtonStyle);

        physicalTrait = new SelectBox<>(selectBoxStyle);
        Array<String> items1 = new Array<>();
        items1.add("Beefy");
        items1.add("Athletic");
        items1.add("Loser");
        items1.add("Lambda");
        physicalTrait.setItems(items1);

        level = new SelectBox<>(selectBoxStyle);
        Array<String> items2 = new Array<>();
        for(int i=2; i!=41;i++) {
            String e = Integer.toString(i);
            items2.add(e);
        }
        level.setItems(items2);

        name = new TextField("",textFieldStyle);

        goBack = new TextButton("Go back", textButtonStyle);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(10, 0, 10, 0);
        table.add(physicalTraitLabel).fillX().uniform();
        table.add(physicalTrait).fillX().uniformX();
        table.row().pad(10, 0, 10, 0);
        table.add(levelLabel).fillX().uniform();
        table.add(level).fillX().uniformX();
        table.row().pad(10, 0,10,0);
        table.add(nameLabel).fillX().uniform();
        table.add(name).fillX().uniformX();
        table.row().pad(10,0,10,0);
        table.add(goBack).fillX().uniformX();
        table.add(next).fillX().uniformX();

        next.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Player newPlayer = buildPlayer();
                PointDistributionMenuScreen screen = new PointDistributionMenuScreen(app,newPlayer);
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
        int levelSelected =  Integer.parseInt(level.getSelected());

        ArrayList<MagicalType> magicalSchools = new ArrayList<>();
        magicalSchools.add(MagicalType.ALGO);
        magicalSchools.add(MagicalType.BDD);
        magicalSchools.add(MagicalType.GL);
        magicalSchools.add(MagicalType.NETWORKS);
        magicalSchools.add(MagicalType.SECU);

        int randomIndex = getRandomNumberInRange(0,4);

        if(physicaltraitSelected.equals("Beefy")) {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.BEEFY);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),levelSelected),nameEntered);
            return newPlayer;
        }
        if(physicaltraitSelected.equals("Athletic")) {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.ATHLETIC);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),levelSelected),nameEntered);
            return newPlayer;
        }
        if(physicaltraitSelected.equals("Loser")) {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.LOSER);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),levelSelected),nameEntered);
            return newPlayer;
        } else {
            PhysicalTrait p = new PhysicalTrait(PhysicalType.LAMBDA);
            Player newPlayer = new Player(new Characteristic(p, new MagicalSchool(magicalSchools.get(randomIndex)),levelSelected),nameEntered);
            return newPlayer;
        }
    }

    @Override
    public void show() {

    }
}
