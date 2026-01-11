package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.Entities.Hero;
import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.mob.Player;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

public class TriplePointDistributionMenu extends AbstractScreen {

    protected Stage stage;
    protected ScalingViewport viewport;
    protected Window triplePointDistribution;

    protected Label strengthLabel;
    protected Label agilityLabel;
    protected Label defenseLabel;
    protected Label intelligenceLabel;

    protected SelectBox<String> strength;
    protected SelectBox<String> agility;
    protected SelectBox<String> defense;
    protected SelectBox<String> intelligence;

    protected TextButton resume;

    protected Table table;

    protected Hero hero;

    protected InGameScreen game;

    public TriplePointDistributionMenu(MyGdxGame app, final Hero hero, final InGameScreen game) {
        super(app);

        this.hero = hero;
        this.game = game;

        viewport = new ScalingViewport(Scaling.stretch, 496, 272, new OrthographicCamera());
        stage = new Stage(viewport, app.batch);

        table = new Table();
        table.center();
        table.setFillParent(true);

        strengthLabel = new Label("Strength: ",skin);
        agilityLabel = new Label("Agility: ",skin);
        defenseLabel = new Label("Defense", skin);
        intelligenceLabel = new Label("Intelligence", skin);

        strength = new SelectBox<>(skin);
        agility = new SelectBox<>(skin);
        defense = new SelectBox<>(skin);
        intelligence = new SelectBox<>(skin);

        Array<String> items = new Array<>();
        for(int i=0;i!=4;i++) {
            String e = Integer.toString(i);
            items.add(e);
        }

        strength.setItems(items);
        defense.setItems(items);
        agility.setItems(items);
        intelligence.setItems(items);

        resume = new TextButton("Resume",skin);

        resume.addListener((new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {

                int selectedStrength = Integer.parseInt(strength.getSelected());
                int selectedAgility = Integer.parseInt(agility.getSelected());
                int selectedDefense = Integer.parseInt(defense.getSelected());
                int selectedIntelligence = Integer.parseInt(intelligence.getSelected());

                if(!(selectedStrength + selectedAgility + selectedDefense + selectedIntelligence == 3)){
                    Dialog a = new Dialog("Master of Mons",skin);
                    a.text("You need to distribute 3 points");
                    TextButton ok = new TextButton("Ok", skin);
                    a.button(ok);
                    ok.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {
                            stage.clear();
                        }
                    });
                    a.show(stage);
                }
                if(selectedStrength + selectedAgility + selectedDefense + selectedIntelligence == 3) {
                    hero.setLevelFlag(false);
                    game.setPaused(false);
                    hero.getMobile().getCharact().setStrength(hero.getMobile().getCharact().getStrength()+selectedStrength);
                    hero.getMobile().getCharact().setAgility(hero.getMobile().getCharact().getAgility()+selectedAgility);
                    hero.getMobile().getCharact().setDefense(hero.getMobile().getCharact().getDefense()+selectedDefense);
                    stage.clear();
                }
            }
        }));

        triplePointDistribution = new Window("Level up !, upgrade yours skills", skin);
        triplePointDistribution.setMovable(false);
        triplePointDistribution.padTop(20);
        triplePointDistribution.add(strengthLabel);
        triplePointDistribution.add(strength).row();
        triplePointDistribution.add(agilityLabel);
        triplePointDistribution.add(agility).row();
        triplePointDistribution.add(defenseLabel);
        triplePointDistribution.add(defense).row();
        triplePointDistribution.add(resume).row();
        triplePointDistribution.pack();

        table.add(triplePointDistribution);

        stage.addActor(table);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }

    public void draw(){
        if(hero.isLevelFlag()) {
            game.setPaused(true);
            stage.addActor(table);
            stage.getViewport().apply();
            stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1/60f));
            stage.draw();
            show();
        }
    }
}
