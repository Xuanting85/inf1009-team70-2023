package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

//import collision.Collidable;
import managers.ItemManager;
import screens.AudioManager;

public class Player extends BaseEntity {

	private float speed;
	private Sprite[] playerSprites;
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

	public void update() {
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3;
			if (getX() > 0) { // Check if player is within left screen boundary
				setX(this.getX() - speed);
			}
			isMoving = true;
		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3 + 3;
			if (getX() < Gdx.graphics.getWidth() - getWidth()) { // Check if player is within right screen boundary
				setX(getX() + speed);
			}
			isMoving = true;
		} else {
			currentSpriteIndex = 0;
			isMoving = false;
		}
		stateTime += Gdx.graphics.getDeltaTime();
		boundingBox.x = getX();
		boundingBox.y = getY();	
	}

	public void render() {
		batch.begin();
		if (isMoving) {
			batch.draw(playerSprites[currentSpriteIndex], getX(), getY(), getWidth(), getHeight());
		} else {
			TextureRegion currentFrame = new TextureRegion(playerSprites[0].getTexture());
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

	private Sprite[] loadSprites() {
		Sprite[] playerSprites = new Sprite[6];
		Texture left1 = new Texture("player/boyLeft1.png");
		Texture left2 = new Texture("player/boyLeft2.png");
		Texture left3 = new Texture("player/boyLeft3.png");
		Texture right1 = new Texture("player/boyRight1.png");
		Texture right2 = new Texture("player/boyRight2.png");
		Texture right3 = new Texture("player/boyRight3.png");

		playerSprites[0] = new Sprite(left1);
		playerSprites[1] = new Sprite(left2);
		playerSprites[2] = new Sprite(left3);
		playerSprites[3] = new Sprite(right1);
		playerSprites[4] = new Sprite(right2);
		playerSprites[5] = new Sprite(right3);

		return playerSprites;
	}
	
	

}