package entities;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import collision.Collidable;

public class Ground extends Collidable {

	private static Texture platformTexture = new Texture("images/ground/platform.png");
	private static int platformCount = (int) Math.ceil(Gdx.graphics.getWidth() / platformTexture.getWidth()) + 1;
	private static ArrayList<Ground> platformList = new ArrayList<Ground>();

	public static Texture groundTexture = new Texture("images/ground/ground.png");

	public Ground(float x, float y, float width, float height) {
		super(x, y, width, height);
	}

	public static void initPlatform() {
		for (int i = 0; i < platformCount; i++) {
			Ground platform = new Ground(i * platformTexture.getWidth(), 0, platformTexture.getWidth(),
					platformTexture.getHeight());
			platformList.add(platform);
		}
	}

	public static void drawPlatform(Batch batch) {
		for (Ground platform : platformList) {
			batch.draw(platformTexture, platform.getX(), platform.getY(), platform.getWidth(), platform.getHeight());
		}
	}

	public void draw(SpriteBatch batch) {
		batch.draw(groundTexture, getX(), getY(), getWidth(), getHeight());
	}

	public static ArrayList<Ground> createGroundList() {
		ArrayList<Ground> groundList = new ArrayList<Ground>();
		Ground ground1 = new Ground(200, 125, 200, 50);
		Ground ground2 = new Ground(400, 225, 200, 50);
		Ground ground3 = new Ground(550, 270, 50, 50);
		Ground ground4 = new Ground(700, 125, 300, 50);
		groundList.add(ground1);
		groundList.add(ground2);
		groundList.add(ground3);
		groundList.add(ground4);

		return groundList;
	}

	public static void drawGroundList(SpriteBatch batch, ArrayList<Ground> groundList) {
		for (Ground ground : createGroundList()) {
			ground.draw(batch);
		}
	}

}
