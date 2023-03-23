package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;

public class AudioManager {

	private Music bgMusic;
	private Sound menuClick, collideEffect, badCollideEffect;
	private long soundId;
	private float musicVolume = 1.0f;
	private float soundVolume = 1.0f;
	private float effectVolume = 1.0f;
	private boolean isCollisionSoundEffectEnabled = true;
	private static AudioManager instance; // creates a singleton design pattern - ensure that only one instance of the
											// class can exist at any given time, throughout the application. prevents
											// conflicts

	public AudioManager() {
		bgMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/bgMusic.ogg"));
		menuClick = Gdx.audio.newSound(Gdx.files.internal("sounds/menuClick.wav"));
		collideEffect = Gdx.audio.newSound(Gdx.files.internal("sounds/collide.wav"));
		badCollideEffect = Gdx.audio.newSound(Gdx.files.internal("sounds/badCollide.wav"));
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
		Gdx.app.log("Audio Manager", "stopping music");
		bgMusic.stop();
	}

	public void playSound() {
		soundId = menuClick.play();
		menuClick.setVolume(soundId, soundVolume);
		menuClick.setLooping(soundId, false);
	}

	public void stopSound() {
		Gdx.app.log("Audio Manager", "stopping click sound");
		menuClick.stop();
	}

	public void playEffect() {
		if (isCollisionSoundEffectEnabled) {
			soundId = collideEffect.play();
			collideEffect.setVolume(soundId, effectVolume);
			collideEffect.setLooping(soundId, false);
		}
	}

	public void playBadEffect(){
		if (isCollisionSoundEffectEnabled) {
			soundId = badCollideEffect.play();
			badCollideEffect.setVolume(soundId, effectVolume);
			badCollideEffect.setLooping(soundId, false);
		}
	}

	public void stopEffect() {
		Gdx.app.log("Audio Manager", "stopping collision sound effect");
		collideEffect.stop();
	}

	public void stopBadEffect() {
		Gdx.app.log("Audio Manager", "stopping collision sound effect");
		badCollideEffect.stop();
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

	public boolean isCollisionSoundEffectEnabled() {
		return isCollisionSoundEffectEnabled;
	}

	public void setCollisionSoundEffectEnabled(boolean isChecked) {
		isCollisionSoundEffectEnabled = isChecked;

	}

	public void dispose() {
		bgMusic.dispose();
		menuClick.dispose();
		collideEffect.dispose();
		badCollideEffect.dispose();
	}
}
