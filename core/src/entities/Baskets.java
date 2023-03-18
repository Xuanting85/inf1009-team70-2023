package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;

import collision.Collidable;
import collision.NonCollidable;
import org.w3c.dom.Text;
import screens.AudioManager;

import java.awt.*;

public class Baskets extends Items {

    private TextureRegion[] textures;
    private float[] xPositions, yPositions, speeds;
    private float screenHeight, timer;
    private SpriteBatch batch;
    private int[] itemScores = new int[24];
    private AudioManager audioManager = AudioManager.getInstance();
    private int currentItemIndex;

    

    
    public Baskets(TextureRegion texture, float x, float y){
        super(x, y, texture.getRegionWidth(), texture.getRegionHeight());
	    setTextures(new TextureRegion[] {texture}); 
	    setxPositions(new float[] {x});
	    setyPositions(new float[] {y});
	    speeds = new float[] {0};
	    screenHeight = Gdx.graphics.getHeight();
	    timer = 0;
	    currentItemIndex = 0;
	    batch = new SpriteBatch();

        setTextures(new TextureRegion[5]);
        getTextures()[0] = new TextureRegion(new Texture("images/ground/basket.png"));
        getTextures()[1] = new TextureRegion(new Texture("images/ground/basket.png"));
        getTextures()[2] = new TextureRegion(new Texture("images/ground/basket.png"));
        getTextures()[3] = new TextureRegion(new Texture("images/ground/basket.png"));

        setxPositions(new float[getTextures().length]);
        setyPositions(new float[getTextures().length]);
        screenHeight = Gdx.graphics.getHeight();
        currentItemIndex = MathUtils.random(getTextures().length - 1);
        batch = new SpriteBatch();

//        for (int i = 0; i < getTextures().length; i++) {
//            getxPositions()[i] = MathUtils.random(0, Gdx.graphics.getWidth() - getTextures()[i].getRegionWidth());
//            getyPositions()[i] = MathUtils.random(-screenHeight, -getTextures()[i].getRegionHeight());
//        }

    }

    public TextureRegion[] getTextures() {
        return textures;
    }

    public void setTextures(TextureRegion[] textures) {
        this.textures = textures;
    }

    public float[] getxPositions() {
        return xPositions;
    }

    public void setxPositions(float[] xPositions) {
        this.xPositions = xPositions;
    }

    public float[] getyPositions() {
        return yPositions;
    }

    public void setyPositions(float[] yPositions) {
        this.yPositions = yPositions;
    }

    public void render(Baskets basket) {
        batch.begin();
        batch.draw(getTextures()[currentItemIndex].getTexture(), getxPositions()[currentItemIndex],
        getyPositions()[currentItemIndex]);
		batch.end();
	

        // Check for collision with item
//        Collidable imageObject = new Collidable(basket.getX(), basket.getY(), basket.getWidth(), basket.getHeight());
//        Collidable currentItem = new Collidable(getxPositions()[currentItemIndex], getyPositions()[currentItemIndex],
//                getTextures()[currentItemIndex].getRegionWidth(), getTextures()[currentItemIndex].getRegionHeight());
//        if (imageObject.collideWith(currentItem)) {
//            System.out.println("Boom");
//            audioManager.playEffect();
//            // Increment the collision count
//            itemScores[currentItemIndex]++;
//
//            // Hide the item
//            getyPositions()[currentItemIndex] = screenHeight + getTextures()[currentItemIndex].getRegionHeight();
//
//        }

    }
}


