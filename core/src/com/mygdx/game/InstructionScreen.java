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
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener.ChangeEvent;

public class InstructionScreen extends ScreenAdapter {

	MainGame game;
	Stage stage;

	public InstructionScreen(MainGame game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Change font size
		TextButton.TextButtonStyle style = game.skin.get(TextButton.TextButtonStyle.class);
		style.font.getData().setScale(0.3f); // set font size to 6
		game.skin.add("default", style);

		// Add a label with instructions to the top of the screen
		Label instructionsLabel = new Label(
				"Instructions:\n\n- Use left and right arrow keys to move.\n\n- Press space to jump.", game.skin);
		table.add(instructionsLabel).padTop(0).padBottom(100).colspan(2);
		// Create new row after label
		table.row();

		// Add a back button to return to Title Screen
		TextButton backButton = new TextButton("Back", game.skin);
		backButton.addListener(new ChangeListener() {

			@Override
			public void changed(ChangeEvent event, Actor actor) {
				game.setScreen(new TitleScreen(game));
			}
		});
		table.add(backButton).width(200).height(100).pad(20);

		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(0, 0, 0, 1);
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
		stage.dispose();
	}

}
