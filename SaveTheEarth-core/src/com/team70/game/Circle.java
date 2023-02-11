package com.team70.game;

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

	public void update(float delta) {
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
	}

	public void render() {
		shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
		shapeRenderer.setColor(Color.RED);
		shapeRenderer.circle(this.getX(), this.getY(), radius);
		shapeRenderer.end();
	}

	public boolean detectCollision(Collidable other) {
		// calculate the distance between the center of the circle and the closest point
		// on the rectangle
		float closestX = Math.max(other.getX(), Math.min(this.getX(), other.getX() + other.getWidth()));
		float closestY = Math.max(other.getY(), Math.min(this.getY(), other.getY() + other.getHeight()));

		float distanceX = this.getX() - closestX;
		float distanceY = this.getY() - closestY;

		float distance = (float) Math.sqrt((distanceX * distanceX) + (distanceY * distanceY));

		// return true if the distance is less than the radius of the circle
		return distance < this.radius;
	}

}
