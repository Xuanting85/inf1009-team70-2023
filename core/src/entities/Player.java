package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

import managers.ItemManager;
import managers.InputManager;
import screens.AudioManager;

public class Player extends BaseEntity implements Collidable {

    private float speed;
    private TextureRegion[] playerSprites;
    private int currentSpriteIndex;
    private float stateTime; // for player animation
    private boolean isMoving;
    private Rectangle boundingBox;

    private SpriteBatch batch;
    private AudioManager audioManager = AudioManager.getInstance();

    public Player(float x, float y, float width, float height, float speed) {
        super(x, y, width, height);
        this.speed = speed;
        this.playerSprites = loadSprites();
        this.currentSpriteIndex = 0;
        this.batch = new SpriteBatch();
        this.stateTime = 0f;
        this.isMoving = false;
        this.boundingBox = new Rectangle(x, y, width, height);
    }

    public void update(float delta) {
        InputManager.processInput(this, speed);

        currentSpriteIndex = (currentSpriteIndex + 1) % 3;
        stateTime += delta;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            isMoving = true;
        } else {
            isMoving = false;
        }

        float newX = getX();
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            newX -= speed * delta;
            if (newX < 0) {
                newX = 0;
            }
        } else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            newX += speed * delta;
            if (newX + getWidth() > Gdx.graphics.getWidth()) {
                newX = Gdx.graphics.getWidth() - getWidth();
            }
        }

        setX(newX);
        boundingBox.x = newX;
        boundingBox.y = getY();
    }


    public void render() {
        batch.begin();
        if (isMoving) {
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
                batch.draw(playerSprites[currentSpriteIndex], getX(), getY(), getWidth(), getHeight());
            } else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
                batch.draw(playerSprites[currentSpriteIndex + 3], getX(), getY(), getWidth(), getHeight());
            }
        } else {
            TextureRegion currentFrame = new TextureRegion(playerSprites[0].getTexture());
            if (currentSpriteIndex >= 3) {
                // Player is facing right
                currentFrame.flip(true, false);
            }
            batch.draw(currentFrame, getX(), getY(), getWidth(), getHeight());
        }
        batch.end();
    }




    public Rectangle getBoundingBox() {
        return boundingBox;
    }

    public boolean checkCollision(Collidable other) {
        // Implement the collision check logic between this player and the other Collidable object.
        // You can use bounding box intersection as a simple collision check.
        return this.boundingBox.overlaps(other.getBoundingBox());
    }

    private TextureRegion[] loadSprites() {
        TextureRegion[] playerSprites = new TextureRegion[6];
        Texture left1 = new Texture("player/boyLeft1.png");
        Texture left2 = new Texture("player/boyLeft2.png");
        Texture left3 = new Texture("player/boyLeft3.png");
        Texture right1 = new Texture("player/boyRight1.png");
        Texture right2 = new Texture("player/boyRight2.png");
        Texture right3 = new Texture("player/boyRight3.png");

        playerSprites[0] = new TextureRegion(left1);
        playerSprites[1] = new TextureRegion(left2);
        playerSprites[2] = new TextureRegion(left3);
        playerSprites[3] = new TextureRegion(right1);
        playerSprites[4] = new TextureRegion(right2);
        playerSprites[5] = new TextureRegion(right3);

        return playerSprites;
    }
    
    public void setMoving(boolean moving) {
        this.isMoving = moving;
    }

}
