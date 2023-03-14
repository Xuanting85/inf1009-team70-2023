package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;


public class Player extends Collidable {

	private float radius;
	private float speed;
	private ShapeRenderer shapeRenderer;

	private Sprite[] playerSprites;
	private int currentSpriteIndex;
	private float stateTime; // for player animation
	private boolean isMoving;

	private SpriteBatch batch;

	public Player(float x, float y, float width, float height, float speed) {
		super(x, y, width, height);
		this.radius = radius;
		this.speed = speed;
		//this.shapeRenderer = new ShapeRenderer();
		this.playerSprites = loadSprites();
		this.currentSpriteIndex = 0;
		this.batch = new SpriteBatch();
		this.stateTime = 0f;
		this.isMoving = false;
	}

	public float getRadius() {
		return radius;
	}

	public void setRadius(float radius) {
		this.radius = radius;
	}

	public float getSpeed() {
		return speed;
	}

	public void setSpeed(float speed) {
		this.speed = speed;
	}

	public void update(float delta, Rectangle obstacle) {
		// set jumping speed of character
		float jumpSpeed = 600;

		// set gravity
		float gravity = 200;

		// initialize jump
		float jump = jumpSpeed;

		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3;
			if (getX() > 0) {
				this.setX(this.getX() - speed);
			}
			isMoving = true;
		} else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3 + 3;
			if (getX() < Gdx.graphics.getWidth() - getWidth()) { // Check if player is within right screen boundary
				this.setX(this.getX() + speed);
			}
			isMoving = true;
		} else if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
			currentSpriteIndex = (currentSpriteIndex + 1) % 3 + 3;
			if (getY() < Gdx.graphics.getHeight() - getHeight()) {
				this.setY(this.getY() + jump * delta);
			}
			isMoving = true;
		} else {
			// drop character after jump
			this.setY(this.getY() - gravity * delta);
			currentSpriteIndex = 0;
			isMoving = false;
		}

//		if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
//			this.setY(this.getY() + jump * delta);
//		} else {
//			// drop character after jump
//			this.setY(this.getY() - gravity * delta);
//		}

		// set boundaries so that character does not leave the screen
		if (this.getX() - getWidth() < 0) {
			this.setX(getWidth());
		} else if (this.getX() + getWidth() > Gdx.graphics.getWidth()) {
			this.setX(Gdx.graphics.getWidth() - getWidth());
		}

		if (this.getY() - getHeight() < 0) {
			this.setY(getHeight());
		} else if (this.getY() + getHeight() > Gdx.graphics.getHeight()) {
			this.setY(Gdx.graphics.getHeight() - getHeight());
		}

		if (collidesWith(obstacle)) {
			float playerBottom = getY() - getHeight();
			float rectTop = obstacle.getY() + obstacle.getHeight();
			float rectLeft = obstacle.getX();
			float rectRight = obstacle.getX() + obstacle.getWidth();
			float rectBottom = obstacle.getY();
			float playerLeft = getX() - getWidth();
			float playerRight = getX() + getWidth();
			float playerTop = getY() + getHeight();

			// Check for collision with top side
			if (playerBottom < rectTop && playerTop > rectTop && playerRight > rectLeft && playerLeft < rectRight) {
				setY(rectTop + getHeight());
			}
			// Check for collision with bottom side
			else if (playerTop > rectBottom && playerBottom < rectBottom && playerRight > rectLeft
					&& playerLeft < rectRight) {
				setY(rectBottom - getWidth());
			}
			// Check for collision with left side
			else if (playerRight > rectLeft && playerLeft < rectLeft && playerTop > rectBottom
					&& playerBottom < rectTop) {
				setX(rectLeft - getWidth());
			}
			// Check for collision with right side
			else if (playerLeft < rectRight && playerRight > rectRight && playerTop > rectBottom
					&& playerBottom < rectTop) {
				setX(rectRight + getWidth());
			}
		}

		stateTime += Gdx.graphics.getDeltaTime();

	}

	public void render() {
//	    try {
//	        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
//	        shapeRenderer.setColor(Color.RED);
//	        shapeRenderer.circle(this.getX(), this.getY(), radius);
//	        shapeRenderer.end();
//	    } catch (Exception e) {
//	        Gdx.app.error("Circle", "Error rendering circle: " + e.getMessage());
//	    }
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
		//Texture left1 = app.assets.get("player/boyleft1.png", Texture.class);

		playerSprites[0] = new Sprite(left1);
		playerSprites[1] = new Sprite(left2);
		playerSprites[2] = new Sprite(left3);
		playerSprites[3] = new Sprite(right1);
		playerSprites[4] = new Sprite(right2);
		playerSprites[5] = new Sprite(right3);

		return playerSprites;
	}

	public boolean collidesWith(Rectangle obstacle) {
		return CollisionDetector.collisionCheck(getX(), getY(), getHeight(), getWidth(), obstacle.getX(), obstacle.getY(),
				obstacle.getWidth(), obstacle.getHeight());
	}

}
