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
	private TextureAtlas textureAtlas, textureNRAtlas;
	private Texture backgroundTexture;
	private Sprite leftKey, rightKey, nrSprite;
	private Image leftKeyImage, rightKeyImage, nrImage;
	private Table table, controlsTable;
	private Label titleLabel, controlsLabel, playLabel, backLabel;
	private Group keyGroup, nRecyclableGroup;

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

		controlsTable = new Table();
		controlsLabel = new Label("- Use left and right arrow keys to move", game.getSkin());
		controlsLabel.setFontScale(0.6f);
		controlsLabel.setColor(Color.BLACK);
		controlsTable.add(controlsLabel).pad(20).align(Align.left);

		leftKeyImage = new Image(leftKey);
		rightKeyImage = new Image(rightKey);
		keyGroup = new Group();
		keyGroup.addActor(leftKeyImage);
		rightKeyImage.setX(leftKeyImage.getWidth()); // Position rightKeyImage next to leftKeyImage
		keyGroup.addActor(rightKeyImage);
		controlsTable.add(keyGroup).pad(20).padLeft(30);
		table.add(controlsTable).padBottom(50).left();
		table.row();

		// Add how to play instructions in another column
		playLabel = new Label(
				"- Use the controls to move the player and collect all the items\n- Try to avoid items that are non-recyclable. Collect more than 3 times\n  and you are out",
				game.getSkin());
		playLabel.setFontScale(0.6f);
		playLabel.setColor(Color.BLACK);
		table.add(playLabel).pad(20).padBottom(120).align(Align.left);
		table.row();

		String[] imageNames = { "bananaSkin", "cassette", "orangeSkin", "paperDisposables", "plasticCrockery",
				"stainedFoodContainer", "styrofoam", "woodenChopsticks" };
		Group imageGroup = createImgGroup(imageNames);
		table.add(imageGroup).pad(30).padBottom(50).align(Align.left);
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

	private Group createImgGroup(String[] imageNames) {
		textureNRAtlas = new TextureAtlas(Gdx.files.internal("collectables/nonRecyclables/nonRecycle.txt"));
		nRecyclableGroup = new Group();
		float x = 0;

		for (String imageName : imageNames) {
			nrSprite = textureNRAtlas.createSprite(imageName);
			nrImage = new Image(nrSprite);
			nrImage.setX(x);
			nRecyclableGroup.addActor(nrImage);
			x += nrImage.getWidth() + 5;
		}
		return nRecyclableGroup;
	}
}