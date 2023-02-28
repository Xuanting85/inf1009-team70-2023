package com.mygdx.game;

public abstract class Collidable {

	private float x, y;
	private float width, height;

	public Collidable(float x, float y, float width, float height) {
		if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}

	public float getX() {
		return x;
	}

	public void setX(float x) {
		this.x = x;
	}

	public float getY() {
		return y;
	}

	public void setY(float y) {
		this.y = y;
	}

	public float getWidth() {
		return width;
	}

	public void setWidth(float width) throws IllegalArgumentException {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }

        this.width = width;
        }

	public float getHeight() {
		return height;
	}

	public void setHeight(float height) throws IllegalArgumentException {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }

        this.height = height;
	}

}
