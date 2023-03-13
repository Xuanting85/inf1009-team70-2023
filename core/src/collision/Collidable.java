package collision;

import com.badlogic.gdx.math.Rectangle;

import entities.GameObject;

public class Collidable extends GameObject {

	private Rectangle bounds;

	public Collidable(float x, float y, float width, float height) {
		super(x, y, width, height);
		this.bounds = new Rectangle(x, y, width, height);
	}

	public boolean collideWith(Collidable obj) {
		return this.bounds.overlaps(obj.bounds);
	}

	@Override
	public void render() {
		// TODO Auto-generated method stub

	}

}
