package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

public class InstructionScreen extends ScreenAdapter {

	BaseClass game;
	Stage stage;
	SpriteBatch batch;
	TextureAtlas textureAtlas;
	Sprite leftKey, rightKey, spaceKey;

	public InstructionScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		textureAtlas = new TextureAtlas(Gdx.files.internal("controls/keys.txt"));
		leftKey = textureAtlas.createSprite("leftKey64");
		rightKey = textureAtlas.createSprite("rightKey64");
		spaceKey = textureAtlas.createSprite("spaceKey");

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a instructions label at top of the screen
		Label instructionsHeaderLabel = new Label("INSTRUCTIONS", game.getSkin());
		table.add(instructionsHeaderLabel).pad(50).colspan(2);
		// Create new row after label
		table.row();

		// Add instructions
		Label instructionLabel1 = new Label("- Use left and right arrow keys to move.", game.getSkin());
		instructionLabel1.setFontScale(0.8f);
		table.add(instructionLabel1).pad(30).padBottom(150).align(Align.left);
		table.row();
		Label instructionLabel2 = new Label("- Press space to jump.", game.getSkin());
		instructionLabel2.setFontScale(0.8f);
		table.add(instructionLabel2).pad(30).padBottom(150).align(Align.left);
		table.row();

		// Add a back label to return to Menu Screen
		Label backLabel = new Label("Back", game.getSkin());
		backLabel.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				game.audioManager.playSound();
				game.setScreen(new MenuScreen(game));
			}
		});
		backLabel.setFontScale(0.8f);
		table.add(backLabel).pad(20).colspan(2).center().expandX();

		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		leftKey.setPosition(50, 350);
		leftKey.draw(batch);
		rightKey.setPosition(120, 350);
		rightKey.draw(batch);
		spaceKey.setPosition(50, 110);
		spaceKey.draw(batch);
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
		stage.dispose();
		textureAtlas.dispose();
	}
}
