package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import com.badlogic.gdx.scenes.scene2d.Group;

public class InstructionScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private SpriteBatch batch;
	private TextureAtlas textureAtlas;
	private Texture backgroundTexture;
	private Sprite leftKey, rightKey;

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
		backgroundTexture = new Texture(Gdx.files.internal("images/background.png"));
		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a instructions label at top of the screen
		Label titleLabel = new Label("INSTRUCTIONS", game.getSkin());
		titleLabel.setColor(Color.BLACK);
		table.add(titleLabel).padBottom(90).colspan(2);
		// Create new row after label
		table.row();

		// Add instructions
		Label instructionLabel1 = new Label("Use left and right arrow keys to move", game.getSkin());
		instructionLabel1.setFontScale(0.8f);
		instructionLabel1.setColor(Color.BLACK);
		table.add(instructionLabel1).pad(30).padBottom(100).align(Align.left);
		table.row();
		// Add leftkey and rightkey to the table
		Image leftKeyImage = new Image(leftKey);
		Image rightKeyImage = new Image(rightKey);
		// Create a horizontal group to hold both images
		Group keyGroup = new Group();
		keyGroup.addActor(leftKeyImage);
		rightKeyImage.setX(leftKeyImage.getWidth()); // Position rightKeyImage next to leftKeyImage
		keyGroup.addActor(rightKeyImage);

		// Add the group to the table
		table.add(keyGroup).pad(30).align(Align.left);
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
		backLabel.setColor(Color.BLACK);
		table.add(backLabel).padBottom(-40).colspan(2).center().expandX();

		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(Color.OLIVE);
		batch.begin();
		batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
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
