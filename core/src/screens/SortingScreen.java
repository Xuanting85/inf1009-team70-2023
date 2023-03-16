package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import entities.ImageObject;
import entities.Items;
import entities.Player;

import java.awt.*;

public class SortingScreen extends ScreenAdapter {

	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private Items items;
	private BitmapFont font;
	private ImageObject donationBox;
	private ImageObject ewasteBox;
	private ImageObject nonRecBox;
	private ImageObject recBox;

	public SortingScreen(BaseClass game) {
		this.game = game;
//		donationBox = new ImageObject("images/ground/basket.png", 50, 25);
//		ewasteBox = new ImageObject("images/ground/basket.png", 100, 25);
//		nonRecBox = new ImageObject("images/ground/basket.png", 150, 25);
//		recBox = new ImageObject("images/ground/basket.png", 200, 25);
	}

	@Override
	public void show() {

		batch = new SpriteBatch();
		gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
		font = new BitmapFont();

		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				game.setScreen(new GameOverScreen(game));
				return true;
			}
		});
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());


		batch.end();
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		gameBg.dispose();
		batch.dispose();
		font.dispose();
	}

}
