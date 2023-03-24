package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import managers.AudioManager;
import managers.HighScoreManager;

import java.util.List;

public class ScoreScreen extends ScreenAdapter {

    private BaseClass game;
    private Stage stage;
    private SpriteBatch batch;
    private Texture backgroundTexture;
    private Label highScoreLabel, backLabel;
    private HighScoreManager highScoreManager;
    private List<String> top3HighScores;

    public ScoreScreen(BaseClass game) {
        this.game = game;
        highScoreManager = new HighScoreManager();
        stage = new Stage();
        top3HighScores = highScoreManager.getTop3HighScores();
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        backgroundTexture = new Texture(Gdx.files.internal("images/screenBackground.png"));
        // Create a table to organize the UI elements
        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        // Create a label to display the high scores
        highScoreLabel = new Label("High Scores", game.getSkin());
        highScoreLabel.setColor(Color.BLACK);
        highScoreLabel.setAlignment(Align.center);
        table.add(highScoreLabel).padTop(100).colspan(2);
        table.row();

        // Display top 3 high scores in the requested format
        for (int i = 0; i < top3HighScores.size(); i++) {
            String scoreString = top3HighScores.get(i);
            Label scoreLabel = new Label(scoreString, game.getSkin());
            scoreLabel.setColor(Color.BLACK);
            table.add(scoreLabel).pad(20).expandX();
            table.row();
        }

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
        table.add(backLabel).pad(50).colspan(2).center().expandX();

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
