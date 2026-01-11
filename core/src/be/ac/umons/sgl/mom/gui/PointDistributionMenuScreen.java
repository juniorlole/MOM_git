package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.Entities.Hero;
import be.ac.umons.sgl.mom.Maps.Maps;
import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.World.World;
import be.ac.umons.sgl.mom.mob.Player;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;

import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Array;

public class PointDistributionMenuScreen extends AbstractScreen {

    protected Player player;

    protected Table table;

    protected Label shareYourPoints;
    protected Label pointIndicator;

    protected Label strengthLabel;
    protected Label agilityLabel;
    protected Label defenseLabel;
    protected Label intelligenceLabel;

    protected TextButton startPlaying;
    protected TextButton goBack;

    protected SelectBox<String> strength;
    protected SelectBox<String> agility;
    protected SelectBox<String> defense;
    protected SelectBox<String> intelligence;

    public PointDistributionMenuScreen(final MyGdxGame app, Player player) {
        super(app);
        this.player = player;

        TextButton.TextButtonStyle textButtonStyle = skin.get(TextButton.TextButtonStyle.class);
        textButtonStyle.font = moyenTextFont;
        SelectBox.SelectBoxStyle selectBoxStyle = skin.get(SelectBox.SelectBoxStyle.class);
        Label.LabelStyle labelStyle = skin.get(Label.LabelStyle.class);

        strengthLabel = new Label("Strength: ",labelStyle);
        agilityLabel = new Label("Agility: ",labelStyle);
        defenseLabel = new Label("Defense: ",labelStyle);
        intelligenceLabel = new Label("Intelligence: ",labelStyle);

        pointIndicator = new Label("You have "+ this.getPlayerLevel()*3+" points ",labelStyle);
        shareYourPoints = new Label("Share your points",labelStyle);


        startPlaying = new TextButton("Start playing", textButtonStyle);
        goBack = new TextButton("Go back", textButtonStyle);

        strength = new SelectBox<>(selectBoxStyle);
        agility = new SelectBox<>(selectBoxStyle);
        defense = new SelectBox<>(selectBoxStyle);
        intelligence = new SelectBox<>(selectBoxStyle);

        Array<String> items = new Array<>();
        for(int i=0;i!=(this.getPlayerLevel()*3)+1;i++) {
            String e = Integer.toString(i);
            items.add(e);
        }

        strength.setItems(items);
        defense.setItems(items);
        agility.setItems(items);
        intelligence.setItems(items);

        table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        table.row().pad(5, 0, 10, 0);
        table.add(pointIndicator).fillX().uniform();
        table.add(shareYourPoints).fillX().uniform().center();
        table.row().pad(5, 0, 10, 0);
        table.add(strengthLabel).fillX().uniform();
        table.add(strength).fillX().uniformX();
        table.row().pad(5, 0, 10, 0);
        table.add(agilityLabel).fillX().uniform();
        table.add(agility).fillX().uniformX();
        table.row().pad(5, 0,10,0);
        table.add(defenseLabel).fillX().uniform();
        table.add(defense).fillX().uniformX();
        table.row().pad(5,0,10,0);
        table.add(intelligenceLabel).fillX().uniform();
        table.add(intelligence).fillX().uniformX();
        table.row().pad(5,0,10,0);
        table.add(goBack).fillX().uniformX();
        table.add(startPlaying).fillX().uniformX();

        startPlaying.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {

                int totalPoints = getPlayerLevel()*3;

                int selectedStrength = Integer.parseInt(strength.getSelected());
                int selectedAgility = Integer.parseInt(agility.getSelected());
                int selectedDefense = Integer.parseInt(defense.getSelected());
                int selectedIntelligence = Integer.parseInt(intelligence.getSelected());

                if(selectedStrength + selectedAgility + selectedDefense + selectedIntelligence > totalPoints) {
                    // display that the player has spent too much points than he has
                    Dialog a = new Dialog("Master of Mons",skin);
                    a.text("you have spent too much points !");
                    a.button("Ok");
                    a.show(stage);
                }
                if(selectedStrength + selectedAgility + selectedDefense + selectedIntelligence < totalPoints) {
                    // display that the player has spent not enough points
                    Dialog a = new Dialog("Master of Mons",skin);
                    a.text("you did not share all your points !");
                    a.button("Ok");
                    a.show(stage);
                }
                if(selectedStrength + selectedAgility + selectedDefense + selectedIntelligence == totalPoints) {
       
                    Player finalPlayer = getPlayer();
                    finalPlayer.getCharact().setStrength(finalPlayer.getCharact().getStrength()+selectedStrength);
                    finalPlayer.getCharact().setAgility(finalPlayer.getCharact().getAgility()+selectedAgility);
                    finalPlayer.getCharact().setDefense(finalPlayer.getCharact().getDefense()+selectedDefense);
                    finalPlayer.getCharact().setIntelligence(finalPlayer.getCharact().getIntelligence()+selectedIntelligence);

                    InGameScreen screen = new InGameScreen(app,new World(new Hero(16, 16, finalPlayer), new Maps("YOYO"), app));
                    app.switchScreen(screen);
                }
            }
        });

        goBack.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                app.switchScreen(new advancedGameMenuScreen(app));
            }
        });
    }

    public int getPlayerLevel() {
        return this.player.getCharact().getLevel();
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    public void show() {

    }
}
