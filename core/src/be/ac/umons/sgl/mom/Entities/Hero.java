package be.ac.umons.sgl.mom.Entities;

import be.ac.umons.sgl.mom.MyGdxGame;
import be.ac.umons.sgl.mom.Utils.Constants;
import be.ac.umons.sgl.mom.gui.DialogBox;
import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.Player;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

public class Hero extends LivingEntity {

    protected Player mobile;

    protected DialogBox dialogBox;

    protected double healingDelay = 5;

    protected double poisonDelay = 1;

    protected boolean levelFlag;

    protected boolean deathFlag;

    protected boolean currentQuest;

    public Hero(float x, float y, Player mobile) {
        super(x, y);

        this.mobile = mobile;

        moveSpeed = 600f;

        texture = new Texture(Gdx.files.internal("Sprites/NewHero.png"));

        textureRegion = TextureRegion.split(texture, 16, 16);

        currentFrame = textureRegion[0][0];

        stateTime = 0f;

        walkAnimationDown = new Animation<>(0.4f, textureRegion[0][1], textureRegion[0][2]);
        walkAnimationDown.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        walkAnimationUP = new Animation<>(0.4f, textureRegion[2][1], textureRegion[2][2]);
        walkAnimationUP.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        walkAnimationRight = new Animation<>(0.4f, textureRegion[1][1], textureRegion[1][2]);
        walkAnimationRight.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        walkAnimationLeft = new Animation<>(0.4f, textureRegion[3][1], textureRegion[3][2]);
        walkAnimationLeft.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);


        sword = new Texture(Gdx.files.internal("Sprites/Sword - wooden.png"));

        orientation = Orientation.DOWN;


    }

    public void findOrientation(){
        if(orientation == Orientation.DOWN){
            currentFrame = textureRegion[0][0];
        }
        if(orientation == Orientation.UP){
            currentFrame = textureRegion[2][0];
        }
        if(orientation == Orientation.RIGHT){
            currentFrame = textureRegion[1][0];
        }
        if(orientation == Orientation.LEFT){
            currentFrame = textureRegion[3][0];
        }

    }

    public void update(float delta, SpriteBatch batch){


        if (delta == 0) {
            return;
        }
        if (delta > 0.1f) {
            delta = 0.1f;
        }
        stateTime += delta;

        if (numberOfArrowKeysPressed() >= 2) {
            stopMove();
        } else {
            move(delta);
        }

        if(velocity.x == 0 && velocity.y == 0){
            findOrientation();
        }

        afficheSword(this, batch);

        this.updateEffect(this.mobile, delta);
        this.updateLife(delta,this.mobile);
        this.updateBlindnessFlag(this.mobile);
        this.updateCharacteristics(this.mobile);
        this.updateSpeed(this.mobile);

        position.add(velocity);
        oldPos.x = position.x - velocity.x;
        oldPos.y = position.y - velocity.y;



    }

    public boolean pickUpItem(GraphicItem item){
        if(Intersector.overlaps(takeItemsRectangle(), item.rectangleItem())){
            if(Gdx.input.isKeyJustPressed(Input.Keys.E)){
                return this.getMobile().getBag().addObject(item.item);
            }
        }
        return false;
    }

    public void collideWithFriends(GraphicFriends ennemy) {
        if(Intersector.overlaps(ennemy.friendsRectangleCollision(), collisionsRectangle())){
            position.x = oldPos.x;
            position.y = oldPos.y;
        }
    }

    public void collideWithItems(GraphicItem item){
        if(Intersector.overlaps(item.rectangleItem(), collisionsRectangle())){
            position.x = oldPos.x;
            position.y = oldPos.y;
        }
    }

    public void talkFriends(GraphicFriends ennemy, MyGdxGame app) {
        if(Intersector.overlaps(ennemy.friendsRectanglePlayer(), collisionsRectangle())){
            if(Gdx.input.isKeyPressed(Input.Keys.SPACE)){
                dialogBox = new DialogBox(app, ennemy.getMobile().getDialog());
            }
        }
    }


    public void collideWithEnnemy(GraphicEnnemy ennemy, SpriteBatch batch) {
        if(Intersector.overlaps(ennemy.collisionsRectangle(), this.collisionsRectangle())){
            ennemy.setPosition(ennemy.getOldPosX(), ennemy.getOldPosY());
            ennemy.shootHero(this, batch);
            this.position.x = this.oldPos.x;
            this.position.y = this.oldPos.y;
        }
    }

    public void shootEnnemy(GraphicEnnemy ennemy) {
        if(Intersector.overlaps(ennemy.collisionsRectangle(), swordRectangle())){
            if(delayShoot == 0){
                if(Gdx.input.isKeyJustPressed(Input.Keys.B)){
                    ennemy.setDamage(mobile.hitFromPC(ennemy.getMobile(), new WeaponItem("poing", 1)));
                    if(ennemy.getDamage() == 0) {
                        ennemy.setMissedFlag(true);
                    }
                    delayShoot = mobile.getCharact().getCoolDown();

                    if(ennemy.getMobile().getCharact().getCurrentLife() <= 0.00) {
                        double XPreward = ennemy.getMobile().getXPreward(mobile);
                        mobile.setCurrentXPpoints(mobile.getCurrentXPpoints() + XPreward);
                    }
                }
            }
        }
    }
    public void move(float delta){
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            velocity.x = getMoveSpeed();
            currentFrame = walkAnimationRight.getKeyFrame(stateTime);
            orientation = Orientation.RIGHT;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            velocity.x = -(getMoveSpeed());
            currentFrame = walkAnimationLeft.getKeyFrame(stateTime);
            orientation = Orientation.LEFT;

        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            velocity.y = getMoveSpeed();
            currentFrame = walkAnimationUP.getKeyFrame(stateTime);
            orientation = Orientation.UP;

        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            velocity.y = -(getMoveSpeed());
            currentFrame = walkAnimationDown.getKeyFrame(stateTime);
            orientation = Orientation.DOWN;

        }

        velocityProperties(delta);
    }

    public int numberOfArrowKeysPressed()
    {
        int nbFleches = 0;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN))
        {
            nbFleches++;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP))
        {
            nbFleches++;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))
        {
            nbFleches++;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT))
        {
            nbFleches++;
        }
        return nbFleches;
    }

    public Player getMobile() {
        return mobile;
    }

    public DialogBox getDialogBox() {
        return dialogBox;
    }

    public void setDialogBox(DialogBox dialogBox) {
        this.dialogBox = dialogBox;
    }

    public boolean isLevelFlag() {
        return levelFlag;
    }

    public void setLevelFlag(boolean levelFlag) {
        this.levelFlag = levelFlag;
    }

    public Rectangle takeItemsRectangle(){
        return new Rectangle(getX()-16, getY()-16, Constants.WIDTH+32, Constants.HEIGHT+32);
    }

    public boolean isDeathFlag() { return deathFlag; }

    public void setDeathFlag(boolean deathFlag) { this.deathFlag = deathFlag; }

    public boolean isCurrentQuest() {
        return currentQuest;
    }

    public void setCurrentQuest(boolean currentQuest) {
        this.currentQuest = currentQuest;
    }

}
