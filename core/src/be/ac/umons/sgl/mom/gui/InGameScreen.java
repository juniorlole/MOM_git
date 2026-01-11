package be.ac.umons.sgl.mom.gui;


import be.ac.umons.sgl.mom.World.World;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import be.ac.umons.sgl.mom.MyGdxGame;


public class InGameScreen extends AbstractScreen {

    protected Hud hud;

    protected World world;

    protected TriplePointDistributionMenu triplePointDistributionMenu;

    protected InGameMenu inGameMenu;

    protected Inventory inventory;

    protected boolean paused;

    protected DeathScreen deathScreen;

    protected BagScreen bagScreen;


    public InGameScreen(MyGdxGame app, World world) {
        super(app);

        this.world = world;

        camera.setToOrtho(false,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
        camera.update();

        world.getHero().getMobile().getCharact().setCurrentMP(world.getHero().getMobile().getCharact().getMPmax());
        world.getHero().getMobile().getCharact().setCurrentLife(world.getHero().getMobile().getCharact().getMaxLife());

        hud = new Hud(app, world.getHero());

        inGameMenu = new InGameMenu(app,world,this);
        triplePointDistributionMenu = new TriplePointDistributionMenu(app,world.getHero(), this);
        inventory = new Inventory(app, world);
        bagScreen = new BagScreen(app, world);
        deathScreen = new DeathScreen(app, world, this);

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        hud.update();
        if(!(paused)) {
            world.updateMap(delta);
        }
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        world.getHero().setStateTime(world.getHero().getStateTime() + Gdx.graphics.getDeltaTime());
        camera.position.set(world.getHero().getX(), world.getHero().getY(), 0);
        camera.update();
        world.getCurrentMap().render(camera);
        stage.draw();
        app.batch.setProjectionMatrix(camera.combined);
        app.batch.begin();
        world.getHero().draw(app.batch);
        world.getCurrentMap().draw(app.batch);
        if(!(paused)) {
            world.update(delta);
        }
        app.batch.end();
        app.batch.setProjectionMatrix(hud.stage.getCamera().combined);
        hud.stage.draw();
        inventory.draw();
        bagScreen.draw();
        inGameMenu.draw();
        triplePointDistributionMenu.draw();
        deathScreen.draw();

    }


    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose(){

    }

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }


}
