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
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

public class SettingScreen extends ScreenAdapter {

	private BaseClass game;
	private Stage stage;
	private Table table;
	private Label settingsLabel, musicVolumeLabel, soundVolumeLabel, effectCheckLabel, backLabel;
	private Slider musicVolumeSlider;
	private Slider soundVolumeSlider;
	private CheckBox effectCheckBox;

	public SettingScreen(BaseClass game) {
		this.game = game;
		stage = new Stage();
	}

	@Override
	public void show() {
		// Create a table to organize the UI elements
		table = new Table();
		table.setFillParent(true);
		stage.addActor(table);

		// Add a settings label to the top of the screen
		settingsLabel = new Label("Settings", game.getSkin());
		settingsLabel.setAlignment(Align.center);
		table.add(settingsLabel).pad(50).colspan(2);
		// Create new row after label
		table.row();

		// Create a label for the music volume slider
		musicVolumeLabel = new Label("Music Volume", game.getSkin());
		table.add(musicVolumeLabel).pad(20);

		// Create a slider for the music volume
		musicVolumeSlider = new Slider(0, 1, 0.1f, false, game.getSkin());
		musicVolumeSlider.setValue(AudioManager.getInstance().getMusicVolume());
		musicVolumeSlider.addCaptureListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				AudioManager.getInstance().setMusicVolume(musicVolumeSlider.getValue());
			}
		});
		table.add(musicVolumeSlider).pad(20);
		table.row();

		// Create a label for the sound volume slider
		soundVolumeLabel = new Label("Sound Volume", game.getSkin());
		table.add(soundVolumeLabel).pad(20);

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
		table.add(soundVolumeSlider).pad(20);
		table.row();

		// Create a label for the collision sound effect
		effectCheckLabel = new Label("Collision Sound Effect", game.getSkin());

		// Add a checkbox for the collision sound effect used in gameplay
		effectCheckBox = new CheckBox(" ON", game.getSkin());
		effectCheckBox.setChecked(AudioManager.getInstance().isCollisionSoundEffectEnabled());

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
		game.dispose();
		stage.dispose();
	}
}
