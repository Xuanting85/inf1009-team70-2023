package com.team70.game;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Rectangle extends Collidable {

	private ShapeRenderer shapeRenderer;
	
	public Rectangle(float x, float y, float width, float height) {
		super(x, y, width, height);
		this.shapeRenderer = new ShapeRenderer();
	}

	public void render() {
		shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
		shapeRenderer.setColor(Color.FOREST);
		shapeRenderer.rect(this.getX(), this.getY(), this.getWidth(), this.getHeight());
		shapeRenderer.end();
	}

}