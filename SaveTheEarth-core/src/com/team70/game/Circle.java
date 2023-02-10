package com.team70.game;
//hello
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Circle {

	private int x, y;
	private int radius;
	private int speed;
	private ShapeRenderer shapeRenderer;

	public Circle(int x, int y, int radius, int speed) {
		this.x = x;
		this.y = y;
		this.radius = radius;
		this.speed = speed;
		this.shapeRenderer = new ShapeRenderer();
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	public void update(float delta) {
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			x -= speed;
		}
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			x += speed;
		}

		int jumpSpeed = 600; // set jumping speed of character
		int gravity = 200; // set gravity
		int jump = jumpSpeed; // initialize jump
		if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
			y += jump * delta;
			jump -= gravity * delta;
		} else {
			y -= gravity * delta; // drop character after jump
		}

		// set boundaries so that character does not leave the screen
		if (x - radius < 0) {
			x = radius;
		} else if (x + radius > Gdx.graphics.getWidth()) {
			x = Gdx.graphics.getWidth() - radius;
		}

		if (y - radius < 0) {
			y = radius;
		} else if (y + radius > Gdx.graphics.getHeight()) {
			y = Gdx.graphics.getHeight() - radius;
		}

	}

	public void render() {
		shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
		shapeRenderer.setColor(Color.RED);
		shapeRenderer.circle(x, y, radius);
		shapeRenderer.end();
	}

}
