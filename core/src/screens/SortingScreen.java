package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.team70.game.BaseClass;

import managers.ItemManager;
import managers.SortingManager;

public class SortingScreen extends ScreenAdapter {

    private BaseClass game;
    private SpriteBatch batch;
    private Texture bgTexture;
    private SortingManager sortingManager;

    public SortingScreen(BaseClass game, ItemManager itemManager) {
        this.game = game;
        batch = new SpriteBatch();
        bgTexture = new Texture(Gdx.files.internal("images/gameBackground.png"));
        sortingManager = new SortingManager(game, itemManager); // Pass itemManager instance
        itemManager.spawnCollectedItems(itemManager.getItemScores());
        

    }

    @Override
    public void render(float delta) {
        batch.begin();
        batch.draw(bgTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        sortingManager.render(batch);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        bgTexture.dispose();
    }
}
