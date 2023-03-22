package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;

public class AudioManager {

	private Music bgMusic;
	private Sound menuClick, soundEffect;
	private long soundId;
	private float musicVolume = 1.0f;
	private float soundVolume = 1.0f;
	private float effectVolume = 1.0f;
    private static AudioManager instance;

	public AudioManager() {
		bgMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/bgMusic.ogg"));
		menuClick = Gdx.audio.newSound(Gdx.files.internal("sounds/menuClick.wav"));
		soundEffect = Gdx.audio.newSound(Gdx.files.internal("sounds/collide.wav"));
	}

	public static AudioManager getInstance() {
		if (instance == null) {
			instance = new AudioManager();
		}
		return instance;
	}

	public void playMusic() {
		bgMusic.setVolume(0.2f);
		bgMusic.setLooping(true);
		bgMusic.play();
	}

	public void stopMusic() {
		bgMusic.stop();
	}

	public void playSound() {
		soundId = menuClick.play();
		menuClick.setVolume(soundId, soundVolume);
		menuClick.setLooping(soundId, false);
	}

	public void stopSound() {
		menuClick.stop();
	}

	public void playEffect() {
		soundId = soundEffect.play();
		soundEffect.setVolume(soundId, effectVolume);
		soundEffect.setLooping(soundId, false);
	}

	public void stopEffect() {
		soundEffect.stop();
	}

	public float getMusicVolume() {
		return musicVolume;
	}

	public void setMusicVolume(float volume) {
		this.musicVolume = MathUtils.clamp(volume, 0.0f, 1.0f);
		bgMusic.setVolume(this.musicVolume);
	}

	public float getSoundVolume() {
		return soundVolume;
	}

	public void setSoundVolume(float volume) {
		this.soundVolume = MathUtils.clamp(volume, 0.0f, 1.0f);
	}

	public float getEffectVolume() {
		return effectVolume;
	}

	public void setEffectVolume(float volume) {
		this.effectVolume = MathUtils.clamp(volume, 0.0f, 1.0f);
	}

	public void dispose() {
		bgMusic.dispose();
		menuClick.dispose();
		soundEffect.dispose();
	}
}

// commit for merging purpose