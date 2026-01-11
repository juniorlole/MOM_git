package be.ac.umons.sgl.mom.gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

import be.ac.umons.sgl.mom.MyGdxGame;

import java.util.Random;

import static com.badlogic.gdx.Gdx.app;


public abstract class AbstractScreen implements Screen {

    protected MyGdxGame app;
    protected Stage stage;
    protected OrthographicCamera camera;
    protected ScalingViewport scalingViewport;
    protected Skin skin;

    protected BitmapFont defaultFontTitle;
    protected BitmapFont defaultFont;
    protected BitmapFont smallTextFont;
    protected BitmapFont moyenTextFont;

    protected FreeTypeFontGenerator generator;
    protected FreeTypeFontGenerator.FreeTypeFontParameter parameter;



    public AbstractScreen(MyGdxGame app){
        this.app = app;

        generateStage();
        generateFont();



        skin = new Skin(Gdx.files.internal("Skin/uiskin.json"));
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1/60f));
        stage.draw();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(16/255f,16/255f,16/255f,1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.getViewport().apply();
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1/60f));
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height,true);
        stage.getBatch().setProjectionMatrix(stage.getCamera().combined);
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
        stage.dispose();
    }

    public void generateStage(){
        camera = new OrthographicCamera();
        scalingViewport = new ScalingViewport(Scaling.stretch, 496, 272, camera);
        scalingViewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        stage = new Stage(scalingViewport);
        Gdx.input.setInputProcessor(stage);

    }

    private void generateFont(){
        generator = new FreeTypeFontGenerator(Gdx.files.internal("Font/HighJakarta.ttf"));
        parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 42;
        defaultFont = generator.generateFont(parameter);
        parameter.size = 64;
        defaultFontTitle = generator.generateFont(parameter);
        parameter.size = 14;
        smallTextFont = generator.generateFont(parameter);
        parameter.size = 30;
        moyenTextFont = generator.generateFont(parameter);
        //parameter.size = 20;


        defaultFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        defaultFontTitle.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        smallTextFont.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        generator.dispose();
    }

    protected int getRandomNumberInRange(int min, int max) {

        if (min >= max) {
            throw new IllegalArgumentException("max must be greater than min");
        }

        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }

    public Skin getSkin() {
        return skin;
    }

    public BitmapFont getDefaultFont() {
        return defaultFont;
    }

    public BitmapFont getDefaultFontTitle() {
        return defaultFontTitle;
    }

    public BitmapFont getSmallTextFont() {
        return smallTextFont;
    }
}
