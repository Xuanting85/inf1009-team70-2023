package collision;

import entities.GameObject;

public class Collidable extends GameObject {

	public Collidable(float x, float y, float width, float height) {
		super(x, y, width, height);
	}

	public boolean collideWith(Collidable obj) {
		return false;
	}

	@Override
	public void render() {
		// TODO Auto-generated method stub

	}

}
