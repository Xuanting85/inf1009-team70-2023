package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Circle extends Collidable {

	private float radius;
	private float speed;
	private ShapeRenderer shapeRenderer;

	public Circle(float x, float y, float width, float height, float radius, float speed) {
		super(x, y, width, height);
		this.radius = radius;
		this.speed = speed;
		this.shapeRenderer = new ShapeRenderer();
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
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			this.setX(this.getX() - speed);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			this.setX(this.getX() + speed);
		}

		// set jumping speed of character
		float jumpSpeed = 600;

		// set gravity
		float gravity = 200;

		// initialize jump
		float jump = jumpSpeed;

		if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
			this.setY(this.getY() + jump * delta);
		} else {
			// drop character after jump
			this.setY(this.getY() - gravity * delta);
		}

		// set boundaries so that character does not leave the screen
		if (this.getX() - radius < 0) {
			this.setX(radius);
		} else if (this.getX() + radius > Gdx.graphics.getWidth()) {
			this.setX(Gdx.graphics.getWidth() - radius);
		}

		if (this.getY() - radius < 0) {
			this.setY(radius);
		} else if (this.getY() + radius > Gdx.graphics.getHeight()) {
			this.setY(Gdx.graphics.getHeight() - radius);
		}

		if (collidesWith(obstacle)) {
			float circleBottom = getY() - radius;
			float rectTop = obstacle.getY() + obstacle.getHeight();
			float rectLeft = obstacle.getX();
			float rectRight = obstacle.getX() + obstacle.getWidth();
			float rectBottom = obstacle.getY();
			float circleLeft = getX() - radius;
			float circleRight = getX() + radius;
			float circleTop = getY() + radius;

			// Check for collision with top side
			if (circleBottom < rectTop && circleTop > rectTop && circleRight > rectLeft && circleLeft < rectRight) {
				setY(rectTop + radius);
			}
			// Check for collision with bottom side
			else if (circleTop > rectBottom && circleBottom < rectBottom && circleRight > rectLeft
					&& circleLeft < rectRight) {
				setY(rectBottom - radius);
			}
			// Check for collision with left side
			else if (circleRight > rectLeft && circleLeft < rectLeft && circleTop > rectBottom
					&& circleBottom < rectTop) {
				setX(rectLeft - radius);
			}
			// Check for collision with right side
			else if (circleLeft < rectRight && circleRight > rectRight && circleTop > rectBottom
					&& circleBottom < rectTop) {
				setX(rectRight + radius);
			}
		}

	}

	public void render() {
	    try {
	        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
	        shapeRenderer.setColor(Color.RED);
	        shapeRenderer.circle(this.getX(), this.getY(), radius);
	        shapeRenderer.end();
	    } catch (Exception e) {
	        Gdx.app.error("Circle", "Error rendering circle: " + e.getMessage());
	    }
	}

	public boolean collidesWith(Rectangle obstacle) {
		return CollisionDetector.collisionCheck(getX(), getY(), radius, obstacle.getX(), obstacle.getY(),
				obstacle.getWidth(), obstacle.getHeight());
	}

}
