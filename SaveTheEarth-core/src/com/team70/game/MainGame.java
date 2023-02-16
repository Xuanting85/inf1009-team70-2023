package com.team70.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class MainGame extends Game {

	SpriteBatch batch;
	ShapeRenderer shape;
	BitmapFont font;
	Skin skin;

	@Override
	public void create() {
		batch = new SpriteBatch();
		shape = new ShapeRenderer();		
		font = new BitmapFont();
		skin = new Skin(Gdx.files.internal("skin/glassy-ui.json"));
		setScreen(new TitleScreen(this)); // setScreen() is inherited from Game class & it allows us to switch b/w different screens.
	}

	@Override
	public void dispose() {
		batch.dispose();
		shape.dispose();
		font.dispose();
	}
}
