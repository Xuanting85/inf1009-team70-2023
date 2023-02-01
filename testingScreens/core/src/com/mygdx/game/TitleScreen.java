package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;

public class TitleScreen extends ScreenAdapter { //ScreenAdapter implements Screen w/o defining every function while providing constructors that stores the instance of MyGdxGame passed into its constructors
    MyGdxGame game;
     public TitleScreen(MyGdxGame game) {
        this.game = game;
    }

    @Override
    public void show(){ //automatically called when Screen becomes the current screen
        Gdx.input.setInputProcessor(new InputAdapter() { //InputProcessor checks whether user typed S to start the game
            @Override
            public boolean keyDown(int keyCode) {
                if (keyCode == Input.Keys.S) {
                    game.setScreen(new GameScreen(game)); //and if S is pressed, the current screen will be set to an instance of the GameScreen class
                }
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        game.batch.begin();
        game.font.draw(game.batch, "Title Screen!", Gdx.graphics.getWidth() * .25f, Gdx.graphics.getHeight() * .75f);
        game.font.draw(game.batch, "Click the circle to win.", Gdx.graphics.getWidth() * .25f, Gdx.graphics.getHeight() * .5f);
        game.font.draw(game.batch, "Press S to start.", Gdx.graphics.getWidth() * .25f, Gdx.graphics.getHeight() * .25f);
        game.batch.end();
    }

    @Override
    public void hide(){ //so this screen doesn't appear anymore after it is hidden
        Gdx.input.setInputProcessor(null);
    }
}