package screens;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

import managers.AudioManager;
import managers.HighScoreManager;

public class ScoreScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private Label highScoreLabel, backLabel;
    private HighScoreManager highScoreManager; // Declare an instance variable for HighScoreManager


	public ScoreScreen(BaseClass game) {
		this.game = game;
        highScoreManager = new HighScoreManager(); // Create an instance of HighScoreManager
		stage = new Stage();
	}

	@Override
	public void show() {

	    // Create a table to organize the UI elements
	    Table table = new Table();
	    table.setFillParent(true);
	    stage.addActor(table);

	    // Create a label to display the high scores
	    highScoreLabel = new Label("High Scores", game.getSkin());
	    highScoreLabel.setAlignment(Align.center);
	    table.add(highScoreLabel).padTop(100).colspan(2);
	    // Create new row after label
	    table.row();

	    // Get the high scores from HighScoreManager
	    ArrayList<String> highScoreStrings = highScoreManager.getHighScores();
	    // Display the top 3 high scores in a table
	    for (int i = 0; i < highScoreStrings.size() && i < 3; i++) {
	        Label scoreLabel = new Label(highScoreStrings.get(i), game.getSkin());
	        table.add(scoreLabel).pad(20).expandX();
	        table.row();
	    }

	    // Add a back label to return to Menu Screen
	    backLabel = new Label("Back", game.getSkin());
	    backLabel.addListener(new ClickListener() {
	        @Override
	        public void clicked(InputEvent event, float x, float y) {
	            AudioManager.getInstance().playSound();
	            game.setScreen(new MenuScreen(game));
	        }
	    });
	    backLabel.setFontScale(0.8f);
	    table.add(backLabel).pad(50).colspan(2).center().expandX();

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
