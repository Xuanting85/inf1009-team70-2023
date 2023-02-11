package com.team70.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;

//ScreenAdapter implements Screen w/o defining every function while providing constructors 
// that stores the instance of MyGdxGame passed into its constructors
public class TitleScreen extends ScreenAdapter {

	MainGame game;

	public TitleScreen(MainGame game) {
		this.game = game;
	}

	// automatically called when Screen becomes the current screen
	@Override
	public void show() {

		// InputProcessor checks whether user typed S to start the game
		Gdx.input.setInputProcessor(new InputAdapter() {

			@Override
			public boolean keyDown(int keyCode) {
				if (keyCode == Input.Keys.S) {

					// if S is pressed, the current screen will be set to an instance of the
					// GameScreen class
					game.setScreen(new GameScreen(game));
				}
				return true;
			}
		});
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(1, 0, 1, 0);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		game.batch.begin();
		game.font.draw(game.batch, "Title Screen!", Gdx.graphics.getWidth() * .25f, Gdx.graphics.getHeight() * .75f);
		game.font.draw(game.batch, "Click the circle to win.", Gdx.graphics.getWidth() * .25f,
				Gdx.graphics.getHeight() * .5f);
		game.font.draw(game.batch, "Press S to start.", Gdx.graphics.getWidth() * .25f,
				Gdx.graphics.getHeight() * .25f);
		game.batch.end();
	}

	// this screen doesn't appear anymore after it is hidden
	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}
}