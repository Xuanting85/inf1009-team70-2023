package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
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
	private BitmapFont font;
	private Stage stage;
	private Table gameMenu;
	private Label pauseLabel, returnGameLabel, exitLabel;

	public GameScreen(BaseClass game) {
		this.game = game;
		player = new Player(450, 0, 64, 64, 10);
		items = new Items(0, BaseClass.HEIGHT - 64, 64, 64);
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
		font = new BitmapFont();
		stage = new Stage();

		gameMenu = new Table();
		gameMenu.setFillParent(true);
		gameMenu.setVisible(false); // Hide the menu by default
		stage.addActor(gameMenu);

		pauseLabel = new Label("PAUSE", game.getSkin(), "default");
		pauseLabel.setPosition(BaseClass.WIDTH - 150, BaseClass.HEIGHT - 50);
		pauseLabel.getStyle().fontColor = Color.BLACK;
		stage.addActor(pauseLabel);

		pauseLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				AudioManager.getInstance().stopMusic();
				AudioManager.getInstance().stopEffect();
				gameMenu.setVisible(true); // Show menu when "PAUSE" is clicked
			}
		});

		returnGameLabel = new Label("RETURN TO GAME", game.getSkin());
		returnGameLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				AudioManager.getInstance().playMusic();
				AudioManager.getInstance().playEffect();
				gameMenu.setVisible(false);
			}
		});
		gameMenu.add(returnGameLabel);
		gameMenu.row();

		exitLabel = new Label("EXIT", game.getSkin());
		exitLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				Gdx.app.exit(); // close the program
			}
		});
		gameMenu.add(exitLabel).padTop(50);

		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean touchDown(int x, int y, int pointer, int button) {
				SortingScreen sortingScreen = new SortingScreen(game, items);
				game.setScreen(sortingScreen);
				return true;
			}
		});
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		batch.draw(gameBg, 0, 0, BaseClass.WIDTH, BaseClass.HEIGHT);

		// Render the item scores
		font.draw(batch, "Item Scores:", 10, BaseClass.HEIGHT - 10);
		for (int i = 0; i < items.getTextures().length; i++) {
			String itemName = items.getTextures()[i].toString();
			int itemScore = items.getItemScores()[i];
			font.draw(batch, itemName + ": " + itemScore, 10, BaseClass.HEIGHT - 30 - 20 * i);
		}

		if (!gameMenu.isVisible()) {
			// Render the player and items
			player.update(items);
			player.render();
			items.render(delta, player);
		}
		stage.act(delta);
		stage.draw();
		batch.end();
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		game.dispose();
		gameBg.dispose();
		batch.dispose();
		font.dispose();
		stage.dispose();
	}
}