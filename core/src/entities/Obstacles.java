package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;

import collision.Collidable;

public class Obstacles extends Collidable {

	private Sprite[] obstacleSprites;
	private int currentSpriteIndex;
	private SpriteBatch batch;

	public Obstacles(float x, float y, float width, float height) {
		super(x, y, width, height);
		Texture[] obstacleTextures = loadTextures();
		this.obstacleSprites = new Sprite[obstacleTextures.length];
		for (int i = 0; i < obstacleTextures.length; i++) {
			this.obstacleSprites[i] = new Sprite(obstacleTextures[i]);
		}
		this.currentSpriteIndex = MathUtils.random(obstacleSprites.length - 1);
		this.batch = new SpriteBatch();
	}

	public void render() {
		batch.begin();

		// Generate random positions for the obstacles
		float xPos = MathUtils.random(0, Gdx.graphics.getWidth() - getWidth());
		float yPos = MathUtils.random(0, Gdx.graphics.getHeight() - getHeight());

		batch.draw(obstacleSprites[currentSpriteIndex], xPos, yPos, getWidth(), getHeight());
		batch.end();
	}

	private Texture[] loadTextures() {
		Texture[] obstacleTextures = new Texture[3];
		obstacleTextures[0] = new Texture("images/obstacles/mushroom1.png");
		obstacleTextures[1] = new Texture("images/obstacles/mushroom2.png");
		obstacleTextures[2] = new Texture("images/obstacles/stone.png");
		return obstacleTextures;
	}
}
