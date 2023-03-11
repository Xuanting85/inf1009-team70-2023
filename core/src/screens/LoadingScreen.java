package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

public class LoadingScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	
	public LoadingScreen(BaseClass game) {
	    this.game = game;
	    stage = new Stage();
	}
	
	@Override
	public void show() {

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a settings label to the top of the screen
		Label settingsLabel = new Label("Loading", game.getSkin());
		settingsLabel.setAlignment(Align.center);
		table.add(settingsLabel).padTop(100).colspan(2);
		// Create new row after label
		table.row();


		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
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
