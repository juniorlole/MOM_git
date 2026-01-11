package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.World.World;
import be.ac.umons.sgl.mom.item.GameItem;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

public class BagScreen extends AbstractScreen {


    protected Stage stage;
    protected ScalingViewport viewport;

    protected Window bag;

    protected World world;

    protected ShapeRenderer renderer;

    protected Vector2 rendererPos = new Vector2(7.15f*16, 9.4f*16);

    protected SpriteBatch batch;

    protected Table table;

    protected Image[] objectsBag = new Image[40];

    protected TextButton resume;

    protected Texture texture;

    protected Dialog dialog;

    protected TextButton inventoryButton;
    protected TextButton throwItem;
    protected TextButton backButton;

    public BagScreen(MyGdxGame app, World world){
        super(app);

        this.world= world;

        batch = new SpriteBatch();

        viewport = new ScalingViewport(Scaling.stretch, 496, 272, new OrthographicCamera());
        stage = new Stage(viewport, app.batch);

        renderer = new ShapeRenderer();
        renderer.setColor(Color.WHITE);

        table = new Table();

        table.center();

        table.setFillParent(true);

        bag = new Window("Bag", skin);

        texture = new Texture(Gdx.files.internal("Sprites/vide.png"));

        resume = new TextButton("Resume", skin);
        resume.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                stage.clear();
            }
        });

        for(int i = 0; i < 40; i++){
            Image image = new Image(texture);
            objectsBag[i] = image;
            bag.add(objectsBag[i]).expandX().padRight(10).padLeft(10);
            if((i+1)%8 == 0){
                bag.row();
            }
        }
        table.add(bag);
        table.row();
        table.add(resume);
    }

    public void update(){
        if(world.getHero().getMobile().getBag().isBagChanged()){
            bag.clear();
            for(int i = 0; i < objectsBag.length; i++){
                if(world.getHero().getMobile().getBag().getBagArray()[i] != null){
                    objectsBag[i] = new Image(new Texture("Sprites/"+world.getHero().getMobile().getBag().getBagArray()[i].getName()+".png"));
                    final Dialog e = new Dialog("Que voulez vous faire", skin);
                    final TextButton a1 = new TextButton("Jeter", skin);
                    final TextButton a2 = new TextButton("Inventaire", skin);
                    final TextButton a3 = new TextButton("Retour", skin);
                    final int finalI = i;
                    a1.addListener(throwItem(e, finalI));
                    a2.addListener(bagToInventory(e, finalI));
                    a3.addListener(backBag(e));
                    objectsBag[i].addListener(showMenuBag(e, a1, a2, a3));
                }
                bag.add(objectsBag[i]).expandX().padRight(10).padLeft(10);
                if((i+1)%8 == 0){
                    bag.row();
                }
            }
            world.getHero().getMobile().getBag().setBagChanged(false);
            table.clear();
            table.add(bag);
            table.row();
            table.add(resume);
        }
    }

    public ClickListener showMenuBag(final Dialog e, final TextButton a1, final TextButton a2, final TextButton a3){
        return new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y){
                e.add(a1);
                e.add(a2);
                e.add(a3);
                e.show(stage);

            }
        };
    }

    public ChangeListener throwItem(final Dialog e, final int finalI){
        return new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                world.getHero().getMobile().getBag().getBagArray()[finalI] = null;
                objectsBag[finalI] = new Image(texture);
                world.getHero().getMobile().getBag().setBagChanged(true);
                e.hide();
            }
        };
    }

    public ChangeListener bagToInventory(final Dialog e, final int finalI1){
        return new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                GameItem tmp = world.getHero().getMobile().getBag().getBagArray()[finalI1];
                world.getHero().getMobile().getBag().getBagArray()[finalI1] = world.getHero().getMobile().getBag().getInventory()[3];
                world.getHero().getMobile().getBag().getInventory()[3] = tmp;
                world.getHero().getMobile().getBag().setBagChanged(true);
                world.getHero().getMobile().getBag().setInventoryChanged(true);
                e.hide();
            }
        };
    }

    public ChangeListener backBag(final Dialog e){
        return new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                e.hide();
            }
        };
    }
    public void draw(){
        update();
        if(Gdx.input.isKeyJustPressed(Input.Keys.C)){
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
