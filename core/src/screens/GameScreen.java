package screens;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.team70.game.BaseClass;

import entities.Ground;
import entities.Obstacles;
import entities.Player;

public class GameScreen extends ScreenAdapter {

	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private ArrayList<Ground> groundList;
	private Player player;
	private Obstacles[] obstacles;

	public GameScreen(BaseClass game) {
		this.game = game;
		groundList = Ground.createGroundList();
		player = new Player(50, 50, 64, 64, 1);

		obstacles = new Obstacles[3];
		for (int i = 0; i < obstacles.length; i++) {
			float x = MathUtils.random(0, Gdx.graphics.getWidth() - 32);
			float y = MathUtils.random(0, Gdx.graphics.getHeight() - 32);
			obstacles[i] = new Obstacles(x, y, 32, 32);
		}
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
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
		batch.begin();
		batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		Ground.drawPlatform(batch);
		Ground.drawGroundList(batch, groundList);
		batch.end();

		player.update();
		player.render();
		
		for (Obstacles obstacle : obstacles) {
			obstacle.render();
		}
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