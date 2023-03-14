package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public class GameScreen extends ScreenAdapter {

	MainGame game;

	private SpriteBatch batch;
	private Texture gameBg;
	private Player player;
	Rectangle obstacle1, obstacle2, obstacle3;

	public GameScreen(MainGame game) {
		this.game = game;
		player = new Player(450, 0, 64, 64, 2);
	}

	@Override
	public void show() {
		//player = new Player(450, 0, 64, 64, 2);
		batch = new SpriteBatch();
		//gameBg = game.assets.get("gameBackground.png", Texture.class);
		obstacle1 = new Rectangle(100, 100, 150, 50);
		obstacle2 = new Rectangle(350, 100, 150, 50);
		obstacle3 = new Rectangle(250, 200, 150, 50);

		Gdx.input.setInputProcessor(new InputAdapter() {

			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				int characterY = Gdx.graphics.getHeight() - y;
				if (Vector2.dst(player.getX(), player.getY(), x, characterY) < player.getHeight()) {
					game.setScreen(new EndScreen(game));
				}
				return true;
			}
		});

	}

	@Override
	public void render(float delta) { // game codes goes here
		//Gdx.gl.glClearColor(0, 1, 1, 0);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
//		batch.begin();
//		batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
//		batch.end();

		game.shape.begin(ShapeRenderer.ShapeType.Filled);
		player.render();
		obstacle1.render();
		obstacle2.render();
		obstacle3.render();
		game.shape.end();
		player.update(Gdx.graphics.getDeltaTime(), obstacle1);
		player.update(Gdx.graphics.getDeltaTime(), obstacle2);
		player.update(Gdx.graphics.getDeltaTime(), obstacle3);

//		if (character.collidesWith(obstacle1) || character.collidesWith(obstacle2) || character.collidesWith(obstacle3)) {
//			System.out.println("collided");
//		}
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		batch.dispose();
	}
}