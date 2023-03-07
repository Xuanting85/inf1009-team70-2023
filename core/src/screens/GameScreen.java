package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.team70.game.BaseClass;

public class GameScreen extends ScreenAdapter {

	BaseClass game;
	SpriteBatch batch;
	TextureAtlas textureAtlas;
	Sprite playerSprite;

	private OrthographicCamera gameCamera;
	private Viewport gamePort;

	public GameScreen(BaseClass game) {
		this.game = game;
		gameCamera = new OrthographicCamera();
		gamePort = new FitViewport(800, 480, gameCamera);
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		textureAtlas = new TextureAtlas(Gdx.files.internal("player/playerSprites.txt"));
		playerSprite = textureAtlas.createSprite("boyleft1");

		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				game.setScreen(new GameOverScreen(game));
				return true;
			}
		});
	}

	@Override
	public void render(float delta) { // game codes goes here
		Gdx.gl.glClearColor(0, 1, 1, 0);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		batch.setProjectionMatrix(gameCamera.combined);

		batch.begin();
		playerSprite.setPosition(delta, 0);
		playerSprite.draw(batch);
		batch.end();
	}
	
	@Override
	public void resize(int width, int height) {
		gamePort.update(width, height);
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		textureAtlas.dispose();
	}
}
