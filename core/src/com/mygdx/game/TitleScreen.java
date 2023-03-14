package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.assets.AssetManager;

//ScreenAdapter implements Screen w/o defining every function while providing constructors 
// that stores the instance of MyGdxGame passed into its constructors
public class TitleScreen extends ScreenAdapter {

	MainGame game;
	Stage stage;

	private TextButton createButton(String text, final ScreenAdapter screen) {
		try {
			TextButton button = new TextButton(text, game.skin);
			button.addListener(new ChangeListener() {
				@Override
				public void changed(ChangeEvent event, Actor actor) {
					game.setScreen(screen);
				}
			});
			return button;
		} catch (Exception e) {
			Gdx.app.error("TitleScreen", "Error creating button: " + e.getMessage());
			return null;
		}
	}

	public TitleScreen(MainGame game) {
		this.game = game;
		stage = new Stage();
	}

	// automatically called when Screen becomes the current screen
	@Override
	public void show() {

		// Create table to organize UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Change font size
		TextButton.TextButtonStyle style = game.skin.get(TextButton.TextButtonStyle.class);
		style.font.getData().setScale(0.3f); // set font size to 6
		game.skin.add("default", style);

		// Add a title label to top of the screen
		Label titleLabel = new Label("Save The Earth", game.skin);
		table.add(titleLabel).padTop(100).padBottom(100).colspan(2);
		// Create new row after titleLabel
		table.row();

		// Create first row of buttons
		table.add(createButton("Play", new LoadingScreen(game))).width(200).height(100).pad(10);
		table.add(createButton("Instructions", new InstructionScreen(game))).width(200).height(100).pad(10);

		// Create second row of buttons
		table.row();
		table.add(createButton("Credits", new CreditScreen(game))).width(200).height(100).pad(10);
		table.add(createButton("High Score", new Scoreboard(game))).width(200).height(100).pad(10);

		// Set the input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(1, 0, 1, 0);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		stage.act(delta);
		stage.draw();
	}

	// this screen doesn't appear anymore after it is hidden
	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		stage.dispose();
	}
}