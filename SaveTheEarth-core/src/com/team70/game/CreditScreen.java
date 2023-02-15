package com.team70.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

public class CreditScreen extends ScreenAdapter {

	MainGame game;
	Stage stage;

	public CreditScreen(MainGame game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a title label to the top of the screen
		Label titleLabel = new Label("Credits", game.skin);
		table.add(titleLabel).padTop(50).colspan(2);
		// Create new row after titleLabel
		table.row();

		// Add team members or other credits
		Label creditLabel1 = new Label("Karen Goh Sian Mei", game.skin);
		table.add(creditLabel1).pad(10);
		table.row();

		Label creditLabel2 = new Label("Liew Yong Jun, Javier", game.skin);
		table.add(creditLabel2).pad(10);
		table.row();

		Label creditLabel3 = new Label("Marcus Ong", game.skin);
		table.add(creditLabel3).pad(10);
		table.row();

		Label creditLabel4 = new Label("Michelle Magdalene Trisoeranto", game.skin);
		table.add(creditLabel4).pad(10);
		table.row();

		Label creditLabel5 = new Label("Teo Xuanting", game.skin);
		table.add(creditLabel5).pad(10);
		table.row();

		Label creditLabel6 = new Label("Yuchen Jiang", game.skin);
		table.add(creditLabel6).pad(10);
		table.row();

		// Add a back button to return to Title Screen
		TextButton backButton = new TextButton("Back", game.skin);
		backButton.addListener(new ChangeListener() {

			@Override
			public void changed(ChangeEvent event, Actor actor) {
				game.setScreen(new TitleScreen(game));
			}
		});
		table.add(backButton).width(200).height(60).pad(20);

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
