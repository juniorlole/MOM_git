package be.ac.umons.sgl.mom.Entities;

import be.ac.umons.sgl.mom.Utils.Constants;
import be.ac.umons.sgl.mom.magic.Effect;
import be.ac.umons.sgl.mom.magic.EffectType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import be.ac.umons.sgl.mom.mob.Mobile;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class LivingEntity extends Entity{

    protected Texture texture;
    protected TextureRegion[][] textureRegion;
    protected TextureRegion currentFrame;

    protected float effectDelay = 10;

    protected float moveSpeed;

    protected Vector2 velocity = new Vector2();

    protected Orientation orientation;

    protected Animation<TextureRegion> walkAnimationDown;

    protected Animation<TextureRegion> walkAnimationUP;

    protected Animation<TextureRegion> walkAnimationLeft;

    protected Animation<TextureRegion> walkAnimationRight;

    protected Vector2 oldPos = new Vector2();

    protected Texture sword;

    protected double delayShoot;

    protected Vector2 posSword = new Vector2();

    protected float stateTime = 0f;

    protected double healingDelay = 5;

    protected double poisonDelay = 1;

    public LivingEntity(float x, float y) {
        super(x, y);

    }

    public void directionSword(LivingEntity entity, SpriteBatch batch){

        if(entity.getOrientation() == Orientation.RIGHT){
            batch.draw(entity.getSword(), entity.getX()+Constants.WIDTH, entity.getY());
            entity.setPosSword(entity.getX()+Constants.WIDTH, entity.getY());
        }

        if(entity.getOrientation() == Orientation.LEFT){
            batch.draw(entity.getSword(), entity.getX()-Constants.WIDTH, entity.getY());
            entity.setPosSword(entity.getX()-Constants.WIDTH, entity.getY());
        }

        if(entity.getOrientation() == Orientation.UP){
            batch.draw(entity.getSword(), entity.getX(), entity.getY() + Constants.HEIGHT);
            entity.setPosSword(entity.getX(), entity.getY()+ Constants.HEIGHT);
        }

        if(entity.getOrientation() == Orientation.DOWN){
            batch.draw(entity.getSword(), entity.getX(), entity.getY() - 16);
            entity.setPosSword(entity.getX(), entity.getY() - Constants.HEIGHT);
        }
    }

    public void afficheSword(Hero hero, SpriteBatch batch){
        if(Gdx.input.isKeyJustPressed(Input.Keys.B)){
            directionSword(hero, batch);
        }
    }

    public void afficheSword(GraphicEnnemy ennemy, SpriteBatch batch){
        directionSword(ennemy, batch);
    }

    public void updateLife(float delta, Mobile mobile) {
        healingDelay = healingDelay - delta;
        poisonDelay = poisonDelay - delta;

        if (healingDelay < 0) {
            healingDelay = 0;
        }
        if (healingDelay == 0 && mobile.getCharact().getCurrentLife() < mobile.getCharact().getMaxLife()) {
            mobile.getCharact().setCurrentLife(mobile.getCharact().getCurrentLife() + 1);
            if (mobile.getCharact().getCurrentLife() > mobile.getCharact().getMaxLife()) {
                mobile.getCharact().setCurrentLife(mobile.getCharact().getMaxLife());
            }

            healingDelay = 5;
        }

        if (poisonDelay < 0) {
            poisonDelay = 0;
        }

        if(effectDelay < 0) {
            effectDelay = 0;
        }

        if (poisonDelay == 0 && mobile.getCurrentEffect().getEffectType() == EffectType.POISON) {
            mobile.getCharact().setCurrentLife(mobile.getCharact().getCurrentLife() - 1);
            poisonDelay = 1;
        }
    }

    public void updateEffect(Mobile mobile, float delta) {
        if(mobile.getCurrentEffect().getEffectType() != EffectType.NO_EFFECT)
            effectDelay = effectDelay - delta;

            if(effectDelay < 0) {
                effectDelay = 0;
            }

            if(effectDelay == 0) {
                mobile.getCurrentEffect().setEffectType(EffectType.NO_EFFECT);
            }
    }

    public void updateSpeed(Mobile mobile) {
        if(mobile.getCurrentEffect().getEffectType() == EffectType.SLOWNESS) {
            this.setMoveSpeed(this.getMoveSpeed()/2);
        }
    }

    public void updateCharacteristics(Mobile mobile) {
        if(mobile.getCurrentEffect().getEffectType() == EffectType.APOTHEOSIS) {
            mobile.getCharact().setDefense(mobile.getCharact().getDefense() * (3.00/4.00));
            mobile.getCharact().setStrength(mobile.getCharact().getStrength() * (3.00/4.00));
            mobile.getCharact().setAgility(mobile.getCharact().getAgility() * (3.00/4.00));
        }
    }

    public void updateBlindnessFlag(Mobile mobile) {
        if(mobile.getCurrentEffect().getEffectType() == EffectType.BLINDNESS) {
            mobile.setBlindnessFlag(true);
        }
    }

    public void velocityProperties(float delta) {
        velocity.x = MathUtils.clamp(velocity.x,
                -(getMoveSpeed()), getMoveSpeed());

        velocity.y = MathUtils.clamp(velocity.y, -(getMoveSpeed()), getMoveSpeed());

        if (Math.abs(velocity.x) < 1) {
            velocity.x = 0;
        }

        if (Math.abs(velocity.y) < 1) {
            velocity.y = 0;
        }

        velocity.scl(delta);
        velocity.scl(1/delta);

        velocity.x *= 0.01f;
        velocity.y *= 0.01f;
    }

    public void stopMove(){
        velocity.x = 0;
        velocity.y = 0;
    }

    public float getStateTime() {
        return stateTime;
    }
    public void setStateTime(float stateTime) {
        this.stateTime = stateTime;
    }

    public Rectangle collisionsRectangle(){

        return new Rectangle(position.x, position.y, Constants.WIDTH, Constants.HEIGHT);
    }

    public Rectangle swordRectangle(){
        return new Rectangle(posSword.x, posSword.y, Constants.WIDTH, Constants.HEIGHT);
    }

    public float getMoveSpeed() {
        return moveSpeed;
    }

    public void setMoveSpeed(float speed) {
        moveSpeed = speed;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public Texture getSword() {
        return sword;
    }

    public void setSword(Texture sword) {
        this.sword = sword;
    }

    public void setPosSword(float x, float y) {
        this.posSword.x = x;
        this.posSword.y = y;
    }

    public double getDelayShoot() {
        return delayShoot;
    }

    public void setDelayShoot(double delayShoot) {
        this.delayShoot = delayShoot;
    }

    public float getOldPosX() {
        return oldPos.x;
    }
    public float getOldPosY(){
        return oldPos.y;
    }

    public void setOldPos(float x, float y) {
        this.oldPos.x = x;
        this.oldPos.y = y;
    }

    public void draw(SpriteBatch batch){
        batch.draw(currentFrame, this.getX(), this.getY());
    }
}
