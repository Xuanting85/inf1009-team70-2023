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
import managers.AudioManager;


public class InstructionScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private SpriteBatch batch;
	private TextureAtlas textureAtlas;
	private Texture backgroundTexture;
	private Sprite leftKey, rightKey;
	private Image leftKeyImage, rightKeyImage;
	private Table table, controlsTable;
	private Label titleLabel, instructionLabel1, instructionLabel2, backLabel;
	private Group keyGroup;

	public InstructionScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		textureAtlas = new TextureAtlas(Gdx.files.internal("controls/arrowKeys.txt"));
		leftKey = textureAtlas.createSprite("leftKey64");
		rightKey = textureAtlas.createSprite("rightKey64");
		backgroundTexture = new Texture(Gdx.files.internal("images/screenBackground.png"));
		// Create a table to organize the UI elements
		table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a instructions label at top of the screen
		titleLabel = new Label("INSTRUCTIONS", game.getSkin());
		titleLabel.setColor(Color.BLACK);
		table.add(titleLabel).padBottom(100).colspan(2);
		// Create new row after label
		table.row();

		// Add controls instruction and keygroup in one column
		controlsTable = new Table();
		instructionLabel1 = new Label("Use left and right\narrow keys to move", game.getSkin());
		instructionLabel1.setFontScale(0.8f);
		instructionLabel1.setColor(Color.BLACK);
		controlsTable.add(instructionLabel1).pad(30).padBottom(50).align(Align.left);
		controlsTable.row();

		leftKeyImage = new Image(leftKey);
		rightKeyImage = new Image(rightKey);
		keyGroup = new Group();
		keyGroup.addActor(leftKeyImage);
		rightKeyImage.setX(leftKeyImage.getWidth()); // Position rightKeyImage next to leftKeyImage
		keyGroup.addActor(rightKeyImage);
		controlsTable.add(keyGroup).pad(30).align(Align.left);
		table.add(controlsTable).padRight(50);

		// Add how to play instructions in another column
		instructionLabel2 = new Label(
				"- Use the controls to\n  move the player and\n  collect all the items\n\n"
						+ "\n- Please sort the collected\n  items into the correct\n  bins to earn more\n  points",
				game.getSkin());
		instructionLabel2.setFontScale(0.8f);
		instructionLabel2.setColor(Color.BLACK);
		table.add(instructionLabel2).pad(30).padBottom(50).align(Align.left);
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
		textureAtlas.dispose();
		backgroundTexture.dispose();
	}
}