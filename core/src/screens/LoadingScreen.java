package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.team70.game.BaseClass;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class LoadingScreen extends ScreenAdapter {

	private final BaseClass game;
	private Stage stage;
	private Label settingsLabel;

	private ShapeRenderer shapeRenderer;
	private float progress;
	Texture backgroundTexture;
	SpriteBatch batch;

	public LoadingScreen(final BaseClass game) {
		this.game = game;
		stage = new Stage();
		this.shapeRenderer = new ShapeRenderer();

		this.progress = 0f;

		queueAssets();
	}

	private void queueAssets() {
		game.assets.load("images/gameBackground.png", Texture.class);
		game.assets.load("player/boyLeft1.png", Texture.class);
		game.assets.load("player/boyLeft2.png", Texture.class);
		game.assets.load("player/boyLeft3.png", Texture.class);
		game.assets.load("player/boyRight1.png", Texture.class);
		game.assets.load("player/boyRight2.png", Texture.class);
		game.assets.load("player/boyRight3.png", Texture.class);
	}

	@Override
	public void show() {
		System.out.println("LOADING");
		shapeRenderer.setProjectionMatrix(game.camera.combined);
		batch = new SpriteBatch();
		backgroundTexture = new Texture(Gdx.files.internal("images/background.png"));
		this.progress = 0f;
		queueAssets();

		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a settings label to the top of the screen
		settingsLabel = new Label("Loading...", game.getSkin());
		settingsLabel.setAlignment(Align.center);
		table.add(settingsLabel).padTop(100).colspan(2);
		// Create new row after label
		table.row();

		// Add table to the stage
		stage.addActor(table);

		// Set input processor to the stage
		Gdx.input.setInputProcessor(stage);
	}

	private void update(float delta) { // to keep checking if the assets are done loading
		progress = MathUtils.lerp(progress, game.assets.getProgress(), .1f);
		if (game.assets.update() && progress >= game.assets.getProgress() - .001f) {
			game.setScreen(new GameScreen(game));
		}
	}

	@Override
	public void render(float delta) {
		// ScreenUtils.clear(Color.OLIVE);
		// stage.act(delta);
		// stage.draw();

		// Gdx.gl.glClearColor(1f, 1f, 1f, 1f);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		batch.begin();
		batch.draw(backgroundTexture, 0, 0, BaseClass.WIDTH, BaseClass.HEIGHT);
		batch.end();

		update(delta);

		// ScreenUtils.clear(Color.OLIVE);
		stage.act(delta);
		stage.draw();

		shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
		shapeRenderer.setColor(Color.BLACK);
		shapeRenderer.rect(32, game.camera.viewportHeight / 2 - 8, game.camera.viewportWidth - 64, 16);

		// for progress bar status
		shapeRenderer.setColor(Color.BLUE);
		shapeRenderer.rect(32, game.camera.viewportHeight / 2 - 8, progress * (game.camera.viewportWidth - 64), 16);
		// cant create this for some reason...
		shapeRenderer.end();

//		game.batch.begin();
//		game.font.draw(game.batch, "Game is LOADING", 20,20);
//		game.batch.end();
	}

	@Override
	public void hide() {
		Gdx.input.setInputProcessor(null);
	}

	@Override
	public void dispose() {
		game.dispose();
		stage.dispose();
		shapeRenderer.dispose();
		backgroundTexture.dispose();
		batch.dispose();
	}

}
