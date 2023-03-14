package com.mygdx.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class MainGame extends Game {

	public static final float WIDTH = 1000;
	public static final float HEIGHT = 650;
	public SpriteBatch batch;
	public ShapeRenderer shape;
	public BitmapFont font;
	public Skin skin;
	public AssetManager assets;
	public OrthographicCamera camera;

	@Override
	public void create() {
		assets = new AssetManager();
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, WIDTH, HEIGHT);
		shape = new ShapeRenderer();
		font = new BitmapFont();
		skin = new Skin(Gdx.files.internal("skin/glassy-ui.json"));
		setScreen(new TitleScreen(this)); // setScreen() is inherited from Game class & it allows us to switch b/w different screens.
	}

	@Override
	public void dispose() {
		assets.dispose();
		batch.dispose();
		shape.dispose();
		font.dispose();
	}
}
