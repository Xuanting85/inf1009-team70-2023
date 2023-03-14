package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

import entities.Items;
import entities.Player;

public class GameScreen extends ScreenAdapter {

	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private Player player;
	private Items items;

	public GameScreen(BaseClass game) {
		this.game = game;
		player = new Player(450, 0, 64, 64, 10);
		items = new Items(0, Gdx.graphics.getHeight() - 64, 64, 64);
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
//		Ground.initPlatform();
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		batch.end();

		player.update(items);
		player.render();
		items.render(delta, player);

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