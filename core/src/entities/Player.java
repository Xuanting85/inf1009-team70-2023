package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import collision.Collidable;

public class Player extends Collidable {

	private float speed;
	private Sprite[] playerSprites;
	private int currentSpriteIndex;
	private float stateTime; // for player animation
	private boolean isMoving;
	private boolean isJumping;
	private float jumpHeight;
	private float jumpDuration;

	private SpriteBatch batch;

	public Player(float x, float y, float width, float height, float speed) {
		super(x, y, width, height);
		this.speed = speed;
		this.playerSprites = loadSprites();
		this.currentSpriteIndex = 0;
		this.batch = new SpriteBatch();
		this.stateTime = 0f;
		this.isMoving = false;
		this.isJumping = false;
		this.jumpHeight = 200f;
		this.jumpDuration = 0.5f;
	}

	public void update() {
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3;
			setX(this.getX() - speed);
			isMoving = true;
		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3 + 3;
			setX(getX() + speed);
			isMoving = true;
		} else {
			currentSpriteIndex = 0;
			isMoving = false;
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && !isJumping) {
			isJumping = true;
			jumpHeight = 200f;
			jumpDuration = 0.5f;
		}
		if (isJumping) {
			float jumpSpeed = jumpHeight / jumpDuration;
			if (jumpDuration > 0.25f) { // player is going up
				setY((getY() + jumpSpeed * Gdx.graphics.getDeltaTime()));
			} else { // player is coming down
				setY((getY() - jumpSpeed * Gdx.graphics.getDeltaTime()));
			}
			jumpHeight -= jumpSpeed * Gdx.graphics.getDeltaTime();
			jumpDuration -= Gdx.graphics.getDeltaTime();
			if (jumpDuration <= 0) {
				isJumping = false;
				setY(0); // set player back to ground level
			}
		}
		stateTime += Gdx.graphics.getDeltaTime();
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
