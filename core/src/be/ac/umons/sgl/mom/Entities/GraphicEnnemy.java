package be.ac.umons.sgl.mom.Entities;

import be.ac.umons.sgl.mom.Utils.Constants;
import be.ac.umons.sgl.mom.mob.Enemy;
import be.ac.umons.sgl.mom.mob.PhysicalType;
import be.ac.umons.sgl.mom.mob.State;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;
import java.util.Random;

public class GraphicEnnemy extends LivingEntity {

    protected Enemy mobile;

    protected double damage = 0;

    protected float delayMove = 0f;

    protected int direction = 0;

    protected State state = State.NEUTRAL;

    protected boolean missedFlag;

    protected String sprite;

    public GraphicEnnemy(float x, float y, Enemy mobile) {

        super(x, y);

        this.mobile = mobile;

        if(mobile.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.BEEFY) {
            this.sprite = "Sprites/beefy.png";
        }

        if(mobile.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.ATHLETIC) {
            this.sprite = "Sprites/athletic.png";
        }

        if(mobile.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.LOSER) {
            this.sprite = "Sprites/loser.png";
        }
        if(mobile.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.LAMBDA) {
            this.sprite = "Sprites/lambda.png";
        }

        texture = new Texture(Gdx.files.internal(this.sprite));

        textureRegion = TextureRegion.split(texture, 16, 16);

        currentFrame = textureRegion[0][0];

        orientation = Orientation.DOWN;

        delayShoot = 0;

        moveSpeed = 50f;

        walkAnimationDown = new Animation<>(0.4f, textureRegion[0][0], textureRegion[0][1], textureRegion[0][2]);
        walkAnimationDown.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        walkAnimationUP = new Animation<>(0.4f, textureRegion[2][0], textureRegion[2][1], textureRegion[2][2]);
        walkAnimationUP.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        walkAnimationRight = new Animation<>(0.4f, textureRegion[1][0], textureRegion[1][1], textureRegion[1][2]);
        walkAnimationRight.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        walkAnimationLeft = new Animation<>(0.4f, textureRegion[3][0], textureRegion[3][1], textureRegion[3][2]);
        walkAnimationLeft.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);

        sword = new Texture(Gdx.files.internal("Sprites/Sword - wooden.png"));


    }

    public void update(float delta){

        if(delta == 0){
            return;
        }
        if(delta > 0.1f){
            delta = 0.1f;
        }

        this.stateTime += delta;

        this.delayMove = this.delayMove - delta;

        if (this.delayMove < 0){
            this.delayMove = 0;
        }

        updateDirection();


        if(this.delayMove > 0){
            if(this.state == State.NEUTRAL){
                move();
            }
        }

        this.updateEffect(this.mobile, delta);
        this.updateLife(delta,this.mobile);
        this.updateBlindnessFlag(this.mobile);
        this.updateCharacteristics(this.mobile);
        this.updateSpeed(this.mobile);

        velocityProperties(delta);

        this.position.add(this.velocity);
        this.oldPos.x = this.position.x - this.velocity.x;
        this.oldPos.y = this.position.y - this.velocity.y;



    }

    public void move() {
        if (direction == 1) {
            this.velocity.x = getMoveSpeed();
            currentFrame = walkAnimationRight.getKeyFrame(stateTime);
            orientation = Orientation.RIGHT;
        }
        if (direction == 2) {
            velocity.x = -(getMoveSpeed());
            currentFrame = walkAnimationLeft.getKeyFrame(stateTime);
            orientation = Orientation.LEFT;

        }
        if (direction == 3) {
            velocity.y = getMoveSpeed();
            currentFrame = walkAnimationUP.getKeyFrame(stateTime);
            orientation = Orientation.UP;

        }
        if (direction == 4) {
            velocity.y = -(getMoveSpeed());
            currentFrame = walkAnimationDown.getKeyFrame(stateTime);
            orientation = Orientation.DOWN;
        }
    }

    public void updateDirection() {
        if(delayMove == 0){
            Random random = new Random();
            direction = random.nextInt(6);
            delayMove = 2;
        }
    }
    public void shootHero(Hero hero, SpriteBatch batch){
        if(Intersector.overlaps(this.collisionsRectangle(), hero.collisionsRectangle())){
            if(delayShoot == 0){
                afficheSword(this, batch);
                getMobile().hitFromEnemy(hero.getMobile());
                setDelayShoot(getMobile().getCharact().getCoolDown());
            }
        }
    }

    public void becameAgressif(Hero hero) {
        if(Intersector.overlaps(rectangleFight(), hero.collisionsRectangle())){
            this.state = State.AGRESSIF;
        }
    }

    public void agressifEnnemy(Hero hero) {
        if(state == State.AGRESSIF){
            float x = hero.getX() - getX();
            float y = hero.getY() - getY();

            if(Math.abs(x) > Math.abs(y)){
                if(x > 0){
                    velocity.x = getMoveSpeed();
                    currentFrame = walkAnimationRight.getKeyFrame(stateTime);
                    orientation = Orientation.RIGHT;
                }
                else {
                    velocity.x = -(getMoveSpeed());
                    currentFrame = walkAnimationLeft.getKeyFrame(stateTime);
                    orientation = Orientation.LEFT;
                }
            }
            else{
                if(y > 0){
                    velocity.y = getMoveSpeed();
                    currentFrame = walkAnimationUP.getKeyFrame(stateTime);
                    orientation = Orientation.UP;
                }
                else{
                    velocity.y = -(getMoveSpeed());
                    currentFrame = walkAnimationDown.getKeyFrame(stateTime);
                    orientation = Orientation.DOWN;
                }
            }
        }
    }

    public Enemy getMobile() {
        return mobile;
    }

    public double getDamage() {
        return damage;
    }

    public void setDamage(double damage) {
        this.damage = damage;
    }

    public Rectangle rectangleFight(){
        return new Rectangle(position.x - 5*16, position.y - 5*16, Constants.WIDTH + 11*16, Constants.HEIGHT+11*16);
    }

    public boolean isMissedFlag() { return missedFlag; }

    public void setMissedFlag(boolean missedFlag) { this.missedFlag = missedFlag; }
}
