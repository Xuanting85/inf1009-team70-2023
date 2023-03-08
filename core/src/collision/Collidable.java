package collision;

import entities.GameObject;

public abstract class Collidable extends GameObject {

	public Collidable(int x, int y, int width, int height) {
		super(x, y, width, height);
	}

	@Override
	public void render() {
		// TODO Auto-generated method stub

	}

	public boolean collideWith(Collidable obj) {
		return false;
	}

}
