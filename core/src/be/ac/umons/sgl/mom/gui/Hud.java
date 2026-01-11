package be.ac.umons.sgl.mom.gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScalingViewport;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.Entities.Hero;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Hud extends AbstractScreen {

	protected Stage stage;
	protected ScalingViewport viewport;

	protected Hero hero;

	protected Label levelLabel;
	protected Label lifeLabel;
	protected Label xpLabel;
	protected Label MPlabel;
	protected Label currentSection;

	public Hud(MyGdxGame app, Hero hero) {
		super(app);

		this.hero = hero;

		viewport = new ScalingViewport(Scaling.stretch, 496, 272, new OrthographicCamera());
		stage = new Stage(viewport, app.batch);

		Table table = new Table();
		// Top-Align table
		table.top();
		// make the table fill the entire stage
		table.setFillParent(true);

		levelLabel = new Label("Level : " + hero.getMobile().getCharact().getLevel(), new Label.LabelStyle(getSmallTextFont(), Color.WHITE));
		lifeLabel = new Label("Life : " + hero.getMobile().getCharact().getCurrentLife()+"/"+hero.getMobile().getCharact().getMaxLife(), new Label.LabelStyle(getSmallTextFont(), Color.RED));
		xpLabel = new Label("Xp : " + hero.getMobile().getCurrentXPpoints()+"/"+hero.getMobile().computeXPbar(hero.getMobile().getCharact().getLevel()), new Label.LabelStyle(getSmallTextFont(), Color.GREEN));
		MPlabel = new Label("MP : " + hero.getMobile().getCharact().getCurrentMP()+"/"+hero.getMobile().getCharact().getMPmax(), new Label.LabelStyle((getSmallTextFont()), Color.BLUE));
		currentSection = new Label("Section : " + hero.getMobile().getSection(),new Label.LabelStyle((getSmallTextFont()),Color.ORANGE));

		table.add(levelLabel).expandX().padTop(10);
		table.add(lifeLabel).expandX().padTop(10);
		table.add(xpLabel).expandX().padTop(10);
		table.add(MPlabel).expandX().padTop(10);
		table.add(currentSection).expandX().padTop(10);

		stage.addActor(table);
	}

	public void update(){
		levelLabel.setText("Level : " + hero.getMobile().getCharact().getLevel());
		lifeLabel.setText("Life : "+ this.round(hero.getMobile().getCharact().getCurrentLife(),2)+ "/" + this.round(hero.getMobile().getCharact().getMaxLife(),2));
		xpLabel.setText("Xp : "+ this.round(hero.getMobile().getCurrentXPpoints(),2) + "/" + this.round(hero.getMobile().computeXPbar(hero.getMobile().getCharact().getLevel()),2));
		MPlabel.setText("MP : "+ this.round(hero.getMobile().getCharact().getCurrentMP(),2) + "/" + this.round(hero.getMobile().getCharact().getMPmax(),2));
	}

	public double round(double value, int places) {
		if (places < 0) throw new IllegalArgumentException();

		BigDecimal bd = BigDecimal.valueOf(value);
		bd = bd.setScale(places, RoundingMode.HALF_UP);
		return bd.doubleValue();
	}



	@Override
	public void show() {

	}

	@Override
	public void dispose() {
		stage.dispose();
	}
}
