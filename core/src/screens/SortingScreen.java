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

import entities.Baskets;
import entities.Items;
import entities.Player;
import entities.Items;

public class SortingScreen extends ScreenAdapter {

	Stage stage;
	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private Items items;
	private BitmapFont font;
	private Items newItem;
	private Baskets dBasket;
<<<<<<< HEAD
	private Baskets ewasteBasket;
	private Baskets nonrecBasket;
	private Baskets recBasket;
=======
	private Baskets eBasket;
	private Baskets nonBasket;
	private Baskets recBasket;

>>>>>>> master


	public SortingScreen(BaseClass game, Items items) {
		this.game = game;
	    this.items = items;
		stage = new Stage();
//		items = new Items(0, Gdx.graphics.getHeight() - 64, 64, 64);
	    float itemX = Gdx.graphics.getWidth() / 2 - 32; // Assuming item size is 64x64
	    float itemY = Gdx.graphics.getHeight() / 2 - 32;
	    newItem = new Items(items.getTextures()[0], itemX, itemY);
<<<<<<< HEAD
		dBasket = new Baskets(50, 25, 64, 64);
		ewasteBasket = new Baskets(100, 25, 64, 64);
		nonrecBasket = new Baskets(150, 25, 64, 64);
		recBasket = new Baskets(200, 25, 64, 64);


=======
		dBasket = new Baskets(50, 50, 64, 64);
		eBasket = new Baskets(100, 50, 64, 64);
		nonBasket = new Baskets(150, 50, 64, 64);
		recBasket = new Baskets(200, 50, 64, 64);
>>>>>>> master
		
		}
	

	@Override
	public void show() {
		batch = new SpriteBatch();
		gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
		font = new BitmapFont();

		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
//				game.setScreen(new GameOverScreen(game));
			    float touchX = x;
			    float touchY = Gdx.graphics.getHeight() - y;
				System.out.println("Click");
			    newItem.handleInput(touchX, touchY);
				return true;
				
			}
		});
	}

	@Override
	public void render(float delta) {
	    ScreenUtils.clear(Color.OLIVE);
	    batch.begin();
	    batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

	    // Render the item scores
	    font.draw(batch, "Item Scores:", 10, Gdx.graphics.getHeight() - 10);
	    for (int i = 0; i < items.getTextures().length; i++) {
	        String itemName = items.getTextures()[i].toString();
	        int itemScore = items.getItemScores()[i];
	        font.draw(batch, itemName + ": " + itemScore, 10, Gdx.graphics.getHeight() - 30 - 20*i);
	    }

		dBasket.render();
		eBasket.render();
		nonBasket.render();
		recBasket.render();
	    batch.draw(newItem.getTextures()[0], newItem.getX(), newItem.getY());
		stage.act(delta);
		stage.draw();
		dBasket.render();
		ewasteBasket.render();
		nonrecBasket.render();
		recBasket.render();

	    batch.end();
	}


	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		stage.dispose();
		gameBg.dispose();
		font.dispose();
	}

}
