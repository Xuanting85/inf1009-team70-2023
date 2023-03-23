package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

import managers.AudioManager;

public class CreditScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private SpriteBatch batch;
	private Texture backgroundTexture;
	private Label titleLabel, moduleLabel, teamMemberLabel, backLabel;

	public CreditScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		backgroundTexture = new Texture(Gdx.files.internal("images/screenBackground.png"));

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a title label to the top of the screen
		titleLabel = new Label("CREDITS", game.getSkin());
		titleLabel.setColor(Color.BLACK);
		table.add(titleLabel).pad(50).colspan(2);
		// Create new row after titleLabel
		table.row();

		// Add team members & other credits
		moduleLabel = new Label("Module Code: INF1009 - Object-Oriented Programming", game.getSkin());
		moduleLabel.setFontScale(0.8f);
		moduleLabel.setColor(Color.BLACK);
		table.add(moduleLabel).pad(20).align(Align.left);
		table.row();

		teamMemberLabel = new Label("Team: 70\n\nMembers:\nKaren Goh Sian Mei\nLiew Yong Jun, Javier\nMarcus Ong\n"
				+ "Michelle Magdalene Trisoeranto\nTeo Xuanting\nYuchen Jiang", game.getSkin());
		teamMemberLabel.setFontScale(0.8f);
		teamMemberLabel.setColor(Color.BLACK);
		table.add(teamMemberLabel).pad(20).align(Align.left);
		table.row();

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
		backLabel.setColor(Color.BLACK);
		table.add(backLabel).pad(50).colspan(2).center().expandX();

		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		batch.draw(backgroundTexture, 0, 0, BaseClass.WIDTH, BaseClass.HEIGHT);
		batch.end();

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
		batch.dispose();
		backgroundTexture.dispose();
	}

}
