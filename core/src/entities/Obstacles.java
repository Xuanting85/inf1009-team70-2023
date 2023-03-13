package entities;

import java.util.ArrayList;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import collision.Collidable;

public class Obstacles extends Collidable {

	public static Texture crate = new Texture("images/obstacles/crate.png");

	public Obstacles(float x, float y, float width, float height) {
		super(x, y, width, height);
	}
	
	public void draw(SpriteBatch batch) {
		batch.draw(crate, getX(), getY(), getWidth(), getHeight());
	}

	public static ArrayList<Obstacles> createObstacleList() {
		ArrayList<Obstacles> obstacleList = new ArrayList<Obstacles>();
		Obstacles obstacle1 = new Obstacles(350, 65, 64, 64);
		Obstacles obstacle2 = new Obstacles(400, 225, 64, 64);
		Obstacles obstacle3 = new Obstacles(550, 270, 64, 64);
		Obstacles obstacle4 = new Obstacles(700, 125, 64, 64);
		Obstacles obstacle5 = new Obstacles(700, 125, 64, 64);
		Obstacles obstacle6 = new Obstacles(700, 125, 64, 64);
		obstacleList.add(obstacle1);
		obstacleList.add(obstacle2);
		obstacleList.add(obstacle3);
		obstacleList.add(obstacle4);
		obstacleList.add(obstacle5);
		obstacleList.add(obstacle6);

		return obstacleList;
	}

	public static void drawObstacleList(SpriteBatch batch, ArrayList<Obstacles> obstacleList) {
		for (Obstacles obstacle : createObstacleList()) {
			obstacle.draw(batch);
		}
	}

}
