package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

public class SettingScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private SpriteBatch batch;
	private TextureAtlas textureAtlas;
	private Texture backgroundTexture;
	private Slider musicVolumeSlider;
	private Slider soundVolumeSlider;
	private Sprite music, volume;

	public SettingScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		music = new Sprite(new Texture(Gdx.files.internal("controls/music.png")));
		volume = new Sprite(new Texture(Gdx.files.internal("controls/volume.png")));
		backgroundTexture = new Texture(Gdx.files.internal("images/background.png"));
		// Create a table to organize the UI elements
		Table table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a settings label to the top of the screen
		Label settingsLabel = new Label("Settings", game.getSkin());
		settingsLabel.setColor(Color.BLACK);
		table.add(settingsLabel).pad(50).padBottom(80).colspan(3).expandX().center();
		table.row();


		// Create a label for the music volume slider
		Label musicVolumeLabel = new Label("Music Volume", game.getSkin());
		musicVolumeLabel.setColor(Color.BLACK);
		Image musicImage = new Image(music);
		table.add(musicVolumeLabel).pad(20).left();
		table.add(musicImage).padLeft(10);
		float preferredSliderWidth = 300; // Set the width value as needed
		musicVolumeSlider = new Slider(0, 1, 0.1f, false, game.getSkin());
		musicVolumeSlider.setValue(game.audioManager.getMusicVolume());
		musicVolumeSlider.addCaptureListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				game.audioManager.setMusicVolume(musicVolumeSlider.getValue());
			}
		});
		table.add(musicVolumeSlider).pad(20).right().expandX().width(preferredSliderWidth);
		table.row();
		// Create a label and image for the sound volume slider
		Label soundVolumeLabel = new Label("Sound Volume", game.getSkin());
		soundVolumeLabel.setColor(Color.BLACK);
		Image volumeImage = new Image(volume);
		table.add(soundVolumeLabel).pad(20).left();
		musicVolumeSlider.setColor(Color.BLACK);
		table.add(volumeImage).padLeft(10);

		// Create a slider for the sound volume
		soundVolumeSlider = new Slider(0, 1, 0.1f, false, game.getSkin());
		soundVolumeSlider.setValue(game.audioManager.getSoundVolume());
		soundVolumeSlider.addCaptureListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				game.audioManager.setSoundVolume(soundVolumeSlider.getValue());
				game.audioManager.playSound();
			}
		});
		table.add(soundVolumeSlider).pad(20).right().expandX().width(preferredSliderWidth);
		soundVolumeSlider.setColor(Color.BLACK);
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
		table.add(backLabel).pad(50).colspan(3).center().expandX();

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
	}

}
