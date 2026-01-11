package be.ac.umons.sgl.mom.gui;

import be.ac.umons.sgl.mom.Dialog.Dialog;
import be.ac.umons.sgl.mom.MyGdxGame;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class DialogBox extends AbstractScreen {


    protected SpriteBatch batch;

    protected Dialog dialog;

    protected ShapeRenderer dialogBox;

    protected int nbPhrase;



    public DialogBox(MyGdxGame app, Dialog dialog){
        super(app);

        batch = new SpriteBatch();

        this.dialog = dialog;

        dialogBox = new ShapeRenderer();

        nbPhrase = 1;



    }

    public void printDialog() {

        if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
            nbPhrase++;
        }

        if (nbPhrase <= dialog.getPhrase().size() ){

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < nbPhrase; i++) {
                if (i % 3 == 0) {
                    sb.setLength(0);
                }
                sb.append(dialog.getPhrase().get(i));
                sb.append("\n");
            }



            dialogBox.setColor(Color.BLACK);
            dialogBox.begin(ShapeRenderer.ShapeType.Filled);
            dialogBox.rect(16, 16, 29 * 16, 5 * 16);
            dialogBox.end();

            batch.begin();
            smallTextFont.draw(batch, sb.toString(), 2 * 16, 5 * 16);
            batch.end();
        }
    }


    public void affiche(){
        if (this.getDialog().getPhrase().size() > 0){
            this.printDialog();
        }
    }

    public Dialog getDialog() {
        return dialog;
    }

    @Override
    public void show() {

    }
}
