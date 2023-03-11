package com.team70.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import screens.AudioManager;
import screens.MenuScreen;

public class BaseClass extends Game {

	public static final float WIDTH = 1000;
	public static final float HEIGHT = 650;
	
	public SpriteBatch batch;
	public BitmapFont font;
	public Skin skin;
	public AudioManager audioManager;

	@Override
	public void create() {
		batch = new SpriteBatch();
		font = new BitmapFont();
		setSkin(new Skin(Gdx.files.internal("skin/vhs-ui.json")));
		audioManager = new AudioManager();
		audioManager.playMusic();
		setScreen(new MenuScreen(this)); // setScreen() is inherited from Game class & it allows us to switch b/w
											// different screens.
	}

	public Skin getSkin() {
		return skin;
	}

	public void setSkin(Skin skin) {
		this.skin = skin;
	}

	@Override
	public void dispose() {
		batch.dispose();
		font.dispose();
		audioManager.dispose();
	}
}
