package com.team70.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class MainGame extends Game {

	SpriteBatch batch;
	ShapeRenderer shape;
	BitmapFont font;

	@Override
	public void create() {
		batch = new SpriteBatch();
		shape = new ShapeRenderer();
		font = new BitmapFont();
		setScreen(new TitleScreen(this)); // setScreen() is inherited from Game class & it allows us to switch b/w different screens.
	}

	@Override
	public void dispose() {
		batch.dispose();
		shape.dispose();
		font.dispose();
	}
}
