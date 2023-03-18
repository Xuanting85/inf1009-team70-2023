package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import com.badlogic.gdx.graphics.g2d.TextureRegion;


import entities.Baskets;
import entities.Items;
import entities.Player;

public class SortingScreen extends ScreenAdapter {

	Stage stage;
	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private Items items;
	private BitmapFont font;
	private Items newItem;
	private Baskets dBasket;
	private Baskets eBasket;
	private Baskets nonBasket;
	private Baskets recBasket;


	public SortingScreen(BaseClass game, Items items) {
		this.game = game;
		this.items = items;
		
		// Create a new basket
		TextureRegion basketTexture = new TextureRegion(new Texture("images/ground/basket.png"));
		dBasket = new Baskets(basketTexture, 30, 20);
		eBasket = new Baskets(basketTexture, 100, 20);
		nonBasket = new Baskets(basketTexture, 150, 20);
		recBasket = new Baskets(basketTexture, 200, 20);
	
		items = new Items(0, Gdx.graphics.getHeight() - 64, 64, 64);
		stage = new Stage();
		newItem = new Items(items.getTextures()[0], 64, 32);
	}
	
	@Override
	public void show() {
		batch = new SpriteBatch();
		gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
		font = new BitmapFont();
	
		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				float touchX = x;
				float touchY = Gdx.graphics.getHeight() - y;
				newItem.handleInput(touchX, touchY);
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
		
		// Draw the basket and the item
		// baskets.render();
		batch.draw(eBasket.getTextures()[0], newItem.getX(), newItem.getY());
		batch.draw(dBasket.getTextures()[1], newItem.getX(), newItem.getY());
		batch.draw(nonBasket.getTextures()[2], newItem.getX(), newItem.getY());
		batch.draw(recBasket.getTextures()[3], newItem.getX(), newItem.getY());
		batch.draw(newItem.getTextures()[0], newItem.getX(), newItem.getY());
	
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
