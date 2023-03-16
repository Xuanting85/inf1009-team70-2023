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

import entities.Items;
import entities.Player;

public class SortingScreen extends ScreenAdapter {

	Stage stage;
	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private Items items;
	private BitmapFont font;


	public SortingScreen(BaseClass game, Items items) {
		this.game = game;
	    this.items = items;
		stage = new Stage();
//		items = new Items(0, Gdx.graphics.getHeight() - 64, 64, 64);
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
	    stage.act(delta);
	    stage.draw();

	    batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

	    // Render the item scores
	    font.draw(batch, "Item Scores:", 10, Gdx.graphics.getHeight() - 10);
	    for (int i = 0; i < items.getTextures().length; i++) {
	        String itemName = items.getTextures()[i].toString();
	        int itemScore = items.getItemScores()[i];
	        font.draw(batch, itemName + ": " + itemScore, 10, Gdx.graphics.getHeight() - 30 - 20*i);
	    }

	    batch.end();
	}


	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		stage.dispose();
	}

}