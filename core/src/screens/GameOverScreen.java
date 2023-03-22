package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.team70.game.BaseClass;
import entities.ItemType;

public class GameOverScreen extends ScreenAdapter {

    private BaseClass game;
    private Stage stage;
    private Label gameOverLabel, scoreLabel, restartLabel;
    private int totalScore;


    public GameOverScreen(final BaseClass game, int totalScore) {
        this.game = game;
        this.totalScore = totalScore;

        stage = new Stage();

        // Create a table to organize the UI elements
        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        // Add a game over label to the top of the screen
        gameOverLabel = new Label("GAME OVER!", game.getSkin());
        gameOverLabel.setFontScale(2f);
        table.add(gameOverLabel).padTop(50).colspan(2).center();
        table.row();

        // Add a score label to the screen
        scoreLabel = new Label("Your score: " + totalScore, game.getSkin());
        scoreLabel.setFontScale(1.5f);
        scoreLabel.setAlignment(Align.center);
        table.add(scoreLabel).pad(50).colspan(2);
        table.row();

        // Add a restart label to return to Menu Screen
        restartLabel = new Label("Restart Game", game.getSkin());
        restartLabel.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                AudioManager.getInstance().playSound();
                game.setScreen(new MenuScreen(game));
            }
        });
        restartLabel.setFontScale(0.8f);
        table.add(restartLabel).padTop(100).center().expandX();

        // Add table to the stage
        stage.addActor(table);

        // Set input processor to the stage
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(.5f, 0, .25f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void dispose() {
        game.dispose();
        stage.dispose();
    }
}
