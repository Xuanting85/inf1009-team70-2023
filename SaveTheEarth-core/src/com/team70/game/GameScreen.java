package com.team70.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public class GameScreen extends ScreenAdapter {

	MainGame game;

	Circle character;
	Rectangle obstacle1, obstacle2, obstacle3;

	public GameScreen(MainGame game) {
		this.game = game;
	}

	@Override
	public void dispose() {
	}

	@Override
	public void show() {
		character = new Circle(50, 50, 20, 20, 20, 1);
		obstacle1 = new Rectangle(100, 100, 200, 50);
		obstacle2 = new Rectangle(350, 100, 200, 50);
		obstacle3 = new Rectangle(250, 200, 200, 50);

		Gdx.input.setInputProcessor(new InputAdapter() {

			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				int characterY = Gdx.graphics.getHeight() - y;
				if (Vector2.dst(character.getX(), character.getY(), x, characterY) < character.getRadius()) {
					game.setScreen(new EndScreen(game));
				}
				return true;
			}
		});

	}

	@Override
	public void render(float delta) { // game codes goes here
		Gdx.gl.glClearColor(0, 1, 1, 0);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		game.shape.begin(ShapeRenderer.ShapeType.Filled);
		character.render();
		obstacle1.render();
		obstacle2.render();
		obstacle3.render();
		game.shape.end();
		character.update(Gdx.graphics.getDeltaTime(), obstacle1);
		character.update(Gdx.graphics.getDeltaTime(), obstacle2);
		character.update(Gdx.graphics.getDeltaTime(), obstacle3);

//		if (character.isCollidingWithRectangle(obstacle1) || character.isCollidingWithRectangle(obstacle2) || character.isCollidingWithRectangle(obstacle3)) {
//			System.out.println("collided");
//		}
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}
}