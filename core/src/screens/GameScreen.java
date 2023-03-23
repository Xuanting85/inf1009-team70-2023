package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import entities.Player;
import managers.ItemManager;
//import screens.SortingScreen;
import entities.ItemType;
import managers.AudioManager;
import managers.HighScoreManager;

public class GameScreen extends ScreenAdapter {

	private BaseClass game;
	private SpriteBatch batch;
	private Texture gameBg;
	private Player player;
	private ItemManager itemManager;
	private BitmapFont font;
	private Stage stage;
	private Table gameMenu;
	private Label scoreLabel, pauseLabel, returnGameLabel, returnMenuLabel, exitLabel, healthLabel;
	private float timer;
	private final float targetTime = 100.0f; // The target time in seconds
	private boolean gamePaused = false;
	private int playerHP = 3; //3 = full health, 0 = dead
	private Texture blank;
	private HighScoreManager highScoreManager;

	public GameScreen(BaseClass game) {
		this.game = game;
		player = new Player(450, 0, 64, 64, 10);
		itemManager = new ItemManager(player);
		timer = targetTime;
		blank = new Texture("images/blank.png");
	    highScoreManager = new HighScoreManager(); // create an instance of HighScoreManager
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

		scoreLabel = new Label("ITEMS COLLECTED: ", game.getSkin());
		scoreLabel.setPosition(10, BaseClass.HEIGHT - 50);
		scoreLabel.setColor(Color.BLACK);
		stage.addActor(scoreLabel);

//		healthLabel = new Label("LIFE: ", game.getSkin());
//		healthLabel.setPosition(10, BaseClass.HEIGHT - 60);
//		healthLabel.setColor(Color.BLACK);
//		stage.addActor(healthLabel);

		pauseLabel = new Label("PAUSE", game.getSkin());
		pauseLabel.setPosition(BaseClass.WIDTH - 150, BaseClass.HEIGHT - 50);
		pauseLabel.setColor(Color.BLACK);
		stage.addActor(pauseLabel);

		pauseLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				AudioManager.getInstance().stopMusic();
				AudioManager.getInstance().stopEffect();
				gameMenu.setVisible(true); // Show menu when "PAUSE" is clicked
				gamePaused = true; // Set the gamePaused flag to true
			}
		});

		returnGameLabel = new Label("RETURN TO GAME", game.getSkin());
		returnGameLabel.setColor(Color.BLACK);
		returnGameLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				AudioManager.getInstance().playMusic();
				AudioManager.getInstance().playEffect();
				gameMenu.setVisible(false);
				gamePaused = false; // Set the gamePaused flag to false
			}
		});
		gameMenu.add(returnGameLabel);
		gameMenu.row();

		returnMenuLabel = new Label("RETURN TO MENU", game.getSkin());
		returnMenuLabel.setColor(Color.BLACK);
		returnMenuLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				AudioManager.getInstance().playMusic();
				AudioManager.getInstance().playEffect();
				game.setScreen(new MenuScreen(game));
			}
		});
		gameMenu.row().padTop(50);
		gameMenu.add(returnMenuLabel);

		exitLabel = new Label("EXIT", game.getSkin());
		exitLabel.setColor(Color.BLACK);
		exitLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				Gdx.app.exit(); // close the program
			}
		});
		gameMenu.row().padTop(50);
		gameMenu.add(exitLabel);

		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		if (!gamePaused) { // Only update the timer if the game is not paused
			timer -= delta; // Update the timer
		}
		if (timer <= 0) {
			// Calculate the total score from the item scores
			int totalScore = 0;
			for (int score : itemManager.getItemScores()) {
				totalScore += score;
			}

			// // Write the scores to a text file
			// FileHandle file = Gdx.files.local("score.txt");
			// StringBuilder scoreString = new StringBuilder();
			// ItemType[] allItems = ItemType.values();
			// for (int i = 0; i < itemManager.getItemScores().length; i++) {
			// 	int itemScore = itemManager.getItemScores()[i];
			// 	String itemName = allItems[i].name();
			// 	scoreString.append(itemName).append(": ").append(itemScore).append("\n");
			// }
			// file.writeString(scoreString.toString(), false);
            // Call the saveScore method of HighScoreManager with the total score as argument
            highScoreManager.saveScore(totalScore);
			// Show the GameOverScreen with the total score
			game.setScreen(new GameOverScreen(game, totalScore));
		}

//		if (timer <= 0) {
//	        // Write the scores to a text file
//	        FileHandle file = Gdx.files.local("score.txt");
//	        StringBuilder scoreString = new StringBuilder();
//	        ItemType[] allItems = ItemType.values();
//	        for (int i = 0; i < itemManager.getItemScores().length; i++) {
//	            int itemScore = itemManager.getItemScores()[i];
//	            String itemName = allItems[i].name();
//	            scoreString.append(itemName).append(": ").append(itemScore).append("\n");
//	            
//			timer = 0;
//			itemManager.clearItems(); // Remove all items from the screen
//			game.setScreen(new SortingScreen(game, itemManager)); // Pass itemManager instance
//		}
//        file.writeString(scoreString.toString(), false);
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		batch.draw(gameBg, 0, 0, BaseClass.WIDTH, BaseClass.HEIGHT);

		// Render the item scores
		ItemType[] allItems = ItemType.values();
		int totalScore = 0;
		// font.draw(batch, "Item Scores:", 10, BaseClass.HEIGHT - 10);
		for (int i = 0; i < itemManager.getItemScores().length; i++) {
			int itemScore = itemManager.getItemScores()[i];
		// 	String itemName = allItems[i].name(); // Get the item name from the ItemType enum
			totalScore += itemScore;
		// 	font.draw(batch, itemName + ": " + itemScore, 10, BaseClass.HEIGHT - 30 - 20 * i);
		}

		// Display the timer at the top middle of the screen
		font.draw(batch, String.format("%.2f", timer), BaseClass.WIDTH / 2, BaseClass.HEIGHT - 15);
		font.getData().setScale(2.5f);
		font.setColor(Color.BLACK);

		// Display Total Score
		font.draw(batch, "" + totalScore, 350, BaseClass.HEIGHT - 15);
		font.getData().setScale(2.5f);
		font.setColor(Color.BLACK);



		if (!gameMenu.isVisible()) {
			// Render the player and items
			// Update and render the player and items
			player.update(delta);
			player.render();
			// Render the health bar
//			batch.draw(blank, 0, 0, Gdx.graphics.getWidth() * playerHP, 5);
//			batch.setColor(Color.WHITE);
			itemManager.update(delta);
			itemManager.render(batch);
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