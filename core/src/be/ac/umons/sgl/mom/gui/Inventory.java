package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.World.World;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Window;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

public class Inventory extends AbstractScreen {

    protected Stage stage;
    protected ScalingViewport viewport;

    protected Texture texture;

    protected Image image1;
    protected Image image2;
    protected Image image3;
    protected Image image4;

    protected Window inventory;

    protected World world;

    protected ShapeRenderer renderer;

    protected SpriteBatch batch;

    protected int actualArm = 0;

    protected Table table;

    protected Image[] images = new Image[4];

    public Inventory(MyGdxGame app, final World world){
        super(app);

        this.world= world;

        batch = new SpriteBatch();

        viewport = new ScalingViewport(Scaling.stretch, 496, 272, new OrthographicCamera());
        stage = new Stage(viewport, app.batch);

        renderer = new ShapeRenderer();
        renderer.setColor(Color.WHITE);

        table = new Table();

        table.bottom();

        table.setFillParent(true);

        texture = new Texture(Gdx.files.internal("Sprites/vide.png"));

        image1 = new Image(texture);
        image2 = new Image(texture);
        image3 = new Image(texture);
        image4= new Image(texture);

        images[0] = image1;
        images[1] = image2;
        images[2] = image3;
        images[3] = image4;

        inventory = new Window("Inventory", skin);

        inventory.add(image1).expandX().padRight(10).padLeft(10);
        inventory.add(image2).expandX().padRight(10).padLeft(10);
        inventory.add(image3).expandX().padRight(10).padLeft(10);
        inventory.add(image4).expandX().padRight(10).padLeft(10);

        table.add(inventory);

        stage.addActor(table);
    }

    public void update(){

        if(world.getHero().getMobile().getBag().isInventoryChanged()){
            for(int i = 0; i < images.length ; i++){
                if(world.getHero().getMobile().getBag().getInventory()[i] != null){
                    images[i] = new Image(new Texture("Sprites/"+world.getHero().getMobile().getBag().getInventory()[i].getName()+".png"));
                }
            }
            world.getHero().getMobile().getBag().setInventoryChanged(false);
            inventory.clear();
            for(int i = 0; i < images.length; i++){
                inventory.add(images[i]).expandX().padRight(10).padLeft(10);
            }
            table.clear();
            table.add(inventory);

        }

        if(Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)){
            if(world.getHero().getMobile().getBag().getInventory()[0] != null){
                world.getHero().setSword(new Texture(Gdx.files.internal("Sprites/"+world.getHero().getMobile().getBag().getInventory()[0].getName()+".png")));
            }
            actualArm = 1;
        }
        if(Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)){
            if(world.getHero().getMobile().getBag().getInventory()[1] != null){
                world.getHero().setSword(new Texture(Gdx.files.internal("Sprites/"+world.getHero().getMobile().getBag().getInventory()[1].getName()+".png")));
            }
            actualArm = 2;
        }
        if(Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)){
            if(world.getHero().getMobile().getBag().getInventory()[2] != null){
                world.getHero().setSword(new Texture(Gdx.files.internal("Sprites/"+world.getHero().getMobile().getBag().getInventory()[2].getName()+".png")));
            }
            actualArm = 3;
        }
        if(Gdx.input.isKeyJustPressed(Input.Keys.NUM_4)){
            if(world.getHero().getMobile().getBag().getInventory()[3] != null){
                world.getHero().setSword(new Texture(Gdx.files.internal("Sprites/"+world.getHero().getMobile().getBag().getInventory()[3].getName()+".png")));
            }
            actualArm = 4;
        }

    }

    public void draw(){
        update();
        stage.getViewport().apply();
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1/60f));
        stage.draw();
        drawRenderer();
    }

    public void drawRenderer(){
        renderer.begin(ShapeRenderer.ShapeType.Line);
        if(actualArm == 1){
            renderer.rect(16*11.65f, 2, 16, 16);
        }
        if(actualArm == 2){
            renderer.rect(16*11.65f+36, 2, 16, 16);
        }
        if(actualArm == 3){
            renderer.rect(16*11.65f+72, 2, 16, 16);
        }
        if(actualArm == 4){
            renderer.rect(16*11.65f+108, 2, 16, 16);
        }
        renderer.end();
    }



    @Override
    public void show() {

    }


}
