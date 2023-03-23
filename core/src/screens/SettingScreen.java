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
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

import managers.AudioManager;

import com.badlogic.gdx.utils.Align;

public class SettingScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private SpriteBatch batch;
	private Texture backgroundTexture;
	private Slider musicVolumeSlider;
	private Slider soundVolumeSlider;
	private Sprite music, volume;
	private Image musicImage, volumeImage;
	private Table table;
	private Label settingsLabel, musicVolumeLabel, soundVolumeLabel, effectCheckLabel, backLabel;
	private CheckBox effectCheckBox;

	public SettingScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		batch = new SpriteBatch();
		music = new Sprite(new Texture(Gdx.files.internal("controls/music.png")));
		volume = new Sprite(new Texture(Gdx.files.internal("controls/volume.png")));
		backgroundTexture = new Texture(Gdx.files.internal("images/screenBackground.png"));

		// Create a table to organize the UI elements
		table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a settings label to the top of the screen
		settingsLabel = new Label("Settings", game.getSkin());
		settingsLabel.setAlignment(Align.center);
		settingsLabel.setColor(Color.BLACK);
		table.add(settingsLabel).pad(50).padBottom(100).colspan(3).expandX().center();
		table.row();

		// Create a nested table for music and sound volume controls
		Table volumeControlsTable = new Table();

		// Create a label for the music volume slider
		musicVolumeLabel = new Label("Music Volume", game.getSkin());
		musicVolumeLabel.setColor(Color.BLACK);
		musicImage = new Image(music);
		volumeControlsTable.add(musicVolumeLabel).pad(20).left();
		volumeControlsTable.add(musicImage).padLeft(10);

		float preferredSliderWidth = 250; // Set the width value as needed
		musicVolumeSlider = new Slider(0, 1, 0.1f, false, game.getSkin());
		musicVolumeSlider.setValue(AudioManager.getInstance().getMusicVolume());
		musicVolumeSlider.addCaptureListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				AudioManager.getInstance().setMusicVolume(musicVolumeSlider.getValue());
			}
		});
		volumeControlsTable.add(musicVolumeSlider).padLeft(5).padRight(20).right().expandX()
				.width(preferredSliderWidth);
		volumeControlsTable.row();

		// Create a label and image for the sound volume slider
		soundVolumeLabel = new Label("Sound Volume", game.getSkin());
		soundVolumeLabel.setColor(Color.BLACK);
		volumeImage = new Image(volume);
		volumeControlsTable.add(soundVolumeLabel).pad(20).left();
		musicVolumeSlider.setColor(Color.BLACK);
		volumeControlsTable.add(volumeImage).padLeft(10);

		// Create a slider for the sound volume
		soundVolumeSlider = new Slider(0, 1, 0.1f, false, game.getSkin());
		soundVolumeSlider.setValue(AudioManager.getInstance().getSoundVolume());
		soundVolumeSlider.addCaptureListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				AudioManager.getInstance().setSoundVolume(soundVolumeSlider.getValue());
				AudioManager.getInstance().playSound();
			}
		});
		volumeControlsTable.add(soundVolumeSlider).padLeft(5).padRight(20).right().expandX()
				.width(preferredSliderWidth);
		soundVolumeSlider.setColor(Color.BLACK);
		volumeControlsTable.row();

		// Add the nested volumeControlsTable to the main table
		table.add(volumeControlsTable).padLeft(60).colspan(3).expandX();
		table.row();

		// Create a label for the collision sound effect
		effectCheckLabel = new Label("Collision Sound Effect", game.getSkin());
		effectCheckLabel.setColor(Color.BLACK);

		// Add a checkbox for the collision sound effect used in gameplay
		effectCheckBox = new CheckBox(" ON", game.getSkin());
		effectCheckBox.setChecked(AudioManager.getInstance().isCollisionSoundEffectEnabled());
		effectCheckBox.getLabel().setColor(Color.BLACK);
		effectCheckBox.addListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				boolean isChecked = effectCheckBox.isChecked();
				AudioManager.getInstance().setCollisionSoundEffectEnabled(isChecked);
				effectCheckBox.setText(isChecked ? " ON" : " OFF");
			}
		});
		table.add(effectCheckLabel).pad(20);
		table.add(effectCheckBox).pad(20);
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
		table.add(backLabel).pad(50).padTop(100).colspan(3).center().expandX();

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
		stage.dispose();
	}
}