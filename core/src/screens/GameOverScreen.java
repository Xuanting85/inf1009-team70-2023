package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.team70.game.BaseClass;

public class GameOverScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private Label gameOverLabel, sortLabel1, sortLabel2, restartLabel;

	public GameOverScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		Gdx.input.setInputProcessor(new InputAdapter() {
			@Override
			public boolean keyDown(int keyCode) {
				if (keyCode == Input.Keys.ENTER) {
					game.setScreen(new MenuScreen(game));
					dispose(); // dispose current screen to free up memory
					return true;
				}
				return false;
			}
		});

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a game over label to the top of the screen
		gameOverLabel = new Label("GAME OVER!", game.getSkin());
		table.add(gameOverLabel).pad(50).colspan(2);
		// Create new row after gameOverLabel
		table.row();

		sortLabel1 = new Label("You have sorted: ", game.getSkin());
		table.add(sortLabel1).pad(10);
		table.row();

		sortLabel2 = new Label("Your score: ", game.getSkin());
		table.add(sortLabel2).pad(10);
		table.row();

		// Add a restart label to return to Menu Screen
		restartLabel = new Label("Restart Game", game.getSkin());
		restartLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				AudioManager.getInstance().playSound();
				game.setScreen(new MenuScreen(game));
			}
		});
		restartLabel.setFontScale(0.8f);
		table.add(restartLabel).padTop(100).colspan(2).center().expandX();

		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(.5f, 0, .25f, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		stage.act(delta);
		stage.draw();
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		game.dispose();
		stage.dispose();
	}
}