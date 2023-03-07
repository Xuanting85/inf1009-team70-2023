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
import com.team70.game.BaseClass;

//ScreenAdapter implements Screen w/o defining every function while providing constructors 
//that stores the instance of MyGdxGame passed into its constructors

public class MenuScreen extends ScreenAdapter {

	BaseClass game;
	Stage stage;
	SpriteBatch batch;
	TextureAtlas textureAtlas;
	Sprite backgroundSprite;

	public MenuScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	private Label createLabel(String text, final ScreenAdapter screen) {
		try {
			Label label = new Label(text, game.getSkin(), "default");
			label.addListener(new ClickListener() {
				@Override
				public void clicked(InputEvent event, float x, float y) {
					game.audioManager.playSound();
					game.setScreen(screen);
				}
			});
			return label;
		} catch (Exception e) {
			Gdx.app.error("MenuScreen", "Error creating button: " + e.getMessage());
			return null;
		}
	}

	// automatically called when Screen becomes the current screen
	@Override
	public void show() {
		batch = new SpriteBatch();
		textureAtlas = new TextureAtlas(Gdx.files.internal("images/images.txt"));
		backgroundSprite = textureAtlas.createSprite("background");

		// Create table to organize UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);
		
		// Add a title label to top of the screen
		Label titleLabel = new Label("Save The Earth", game.getSkin());
		titleLabel.setFontScale(3f);
		titleLabel.setColor(Color.GREEN);
		table.add(titleLabel).padBottom(150).colspan(2).center().expandX();
		// Create new row after titleLabel
		table.row();

		table.add(createLabel("PLAY", new GameScreen(game))).pad(5);
		table.add(createLabel("INSTRUCTIONS", new InstructionScreen(game))).pad(5);
		table.row();
		table.add(createLabel("CREDITS", new CreditScreen(game))).pad(10);
		table.add(createLabel("HIGH SCORES", new ScoreScreen(game))).pad(10);
		table.row();
		table.add(createLabel("SETTINGS", new SettingScreen(game))).colspan(2).center().expandX();


		// Set the input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}
	
	@Override
	public void render(float delta) {		
		batch.begin();
		backgroundSprite.setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		backgroundSprite.draw(batch);
		batch.end();
		
		stage.act(delta);
		stage.draw();
	}

	// this screen doesn't appear anymore after it is hidden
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