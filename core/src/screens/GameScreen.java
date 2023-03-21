package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import entities.Player;
import managers.ItemManager;
import screens.SortingScreen;
import entities.ItemType;

public class GameScreen extends ScreenAdapter {

    private BaseClass game;
    private SpriteBatch batch;
    private Texture gameBg;
    private Player player;
    private ItemManager itemManager;
    private BitmapFont font;
    private int[] itemsToKeepCounts = new int[ItemType.values().length];

    public GameScreen(BaseClass game) {
        this.game = game;
        player = new Player(450, 0, 64, 64, 10);
        itemManager = new ItemManager(player);
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
        font = new BitmapFont();

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                SortingScreen sortingScreen = new SortingScreen(game, itemManager, itemsToKeepCounts);
                game.setScreen(sortingScreen);
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.OLIVE);
        batch.begin();
        batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        // Render the item scores
        ItemType[] allItems = ItemType.values();
        font.draw(batch, "Item Scores:", 10, Gdx.graphics.getHeight() - 10);
//        for (int i = 0; i < itemManager.getItemScores().length; i++) {
//            int itemScore = itemManager.getItemScores()[i];
//            String itemName = allItems[i].name(); // Get the item name from the ItemType enum
//            font.draw(batch, itemName + ": " + itemScore, 10, Gdx.graphics.getHeight() - 30 - 20 * i);
//        }
        for (int i = 0; i < itemManager.getItemScores().length; i++) {
            int itemScore = itemManager.getItemScores()[i];
            itemsToKeepCounts[i] += itemScore; // Add the count of each item to itemsToKeepCounts
            String itemName = allItems[i].name();
            font.draw(batch, itemName + ": " + itemScore, 10, Gdx.graphics.getHeight() - 30 - 20 * i);
        }
        

        // Update and render the player and items
        player.update();
        player.render();
        itemManager.update(delta);
        itemManager.render(batch);

        batch.end();
    }


    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {
        gameBg.dispose();
        batch.dispose();
        font.dispose();
    }

}
