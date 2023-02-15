package com.team70.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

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

		// Add a label with instructions to the top of the screen
		Label instructionsLabel = new Label("Instructions:\n\n- Use arrow keys to move.\n\n- Press space to jump.", game.skin);
		table.add(instructionsLabel).padTop(0).colspan(2);
		// Create new row after label
		table.row();

		// Set the input processor to the stage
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
