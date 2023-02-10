package com.team70.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class MainGame extends Game {

	SpriteBatch batch;
	ShapeRenderer shape;
	Circle character;
	Rectangle[] obstacles;
	BitmapFont font;

	@Override
	public void create() {
		batch = new SpriteBatch();
		shape = new ShapeRenderer();
		font = new BitmapFont();
		setScreen(new TitleScreen(this)); //setScreen() is inherited from Game class & it allows us to switch b/w diff screens.

		character = new Circle(50, 50, 20, 5);
		obstacles = new Rectangle[] { new Rectangle(100, 100, 200, 50), new Rectangle(350, 100, 200, 50), new Rectangle(200, 200, 50, 50), new Rectangle(300, 250, 50, 100), new Rectangle(350, 250, 50, 50) };
	}

	@Override
	public void render() {
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		shape.begin(ShapeRenderer.ShapeType.Filled);

		character.render();
		for (Rectangle obstacle : obstacles) {
			obstacle.render();
		}

		shape.end();

		character.update(Gdx.graphics.getDeltaTime());
	}


	@Override
	public void dispose() {
		batch.dispose();
		shape.dispose();
		font.dispose();
	}
}
