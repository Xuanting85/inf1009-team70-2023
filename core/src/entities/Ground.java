package entities;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import collision.Collidable;

public class Ground extends Collidable {

	private static Texture platformTexture = new Texture("images/platform.png");
	private static int platformCount = (int) Math.ceil(Gdx.graphics.getWidth() / platformTexture.getWidth()) + 1;

	public static Texture groundTexture = new Texture("images/ground.png");
	private static ArrayList<Ground> platformList = new ArrayList<Ground>();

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

	public void render(SpriteBatch batch) {
		batch.begin();
		batch.draw(groundTexture, getX(), getY(), getWidth(), getHeight());
		batch.end();
	}

}
