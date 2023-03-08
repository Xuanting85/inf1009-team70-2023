package entities;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public abstract class GameObject {

	private int x, y;
	private int width, height;
	private ShapeRenderer shapeRenderer;

	public GameObject(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.shapeRenderer = new ShapeRenderer();
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}
	
	public abstract void render();
}
