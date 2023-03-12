package screens;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.team70.game.BaseClass;

import entities.Ground;
import entities.Player;

public class GameScreen extends ScreenAdapter {

	BaseClass game;
	SpriteBatch batch;
	OrthographicCamera gameCamera;
	Texture gameBg, groundTexture;
	Player player;

	public GameScreen(BaseClass game) {
		this.game = game;
		player = new Player(50, 50, 64, 64, 1);
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		gameCamera = new OrthographicCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		gameCamera.position.set(gameCamera.viewportWidth / 2, gameCamera.viewportHeight / 2, 0);
		gameCamera.update();
		gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));

		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				game.setScreen(new SortingScreen(game));
				return true;
			}
		});
		Ground.initPlatform();
	}

	@Override
	public void render(float delta) {
		batch.setProjectionMatrix(gameCamera.combined);
		batch.begin();
		batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		Ground.drawPlatform(batch);
		batch.end();

		player.update();
		player.render();
	}

	@Override
	public void resize(int width, int height) {
		gameCamera.viewportWidth = width;
		gameCamera.viewportHeight = height;
		gameCamera.update();
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		gameBg.dispose();
		batch.dispose();
	}
}