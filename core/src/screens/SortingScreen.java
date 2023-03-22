package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;
import managers.ItemManager;
import managers.SortingManager;
import com.badlogic.gdx.utils.Array;
import entities.Item;
import entities.Bin;
import entities.ItemCategory;
import factories.UniversalBinFactory;


public class SortingScreen extends ScreenAdapter {

    private BaseClass game;
    private SpriteBatch batch;
    private Texture sortingBg;
    private BitmapFont font;
    private ItemManager itemManager;
    private SortingManager sortingManager;
    private int[] itemsToKeepCounts;
    
    public SortingScreen(BaseClass game, ItemManager itemManager, int[] itemsToKeepCounts) {
        this.game = game;
        this.itemManager = itemManager;
        this.itemsToKeepCounts = itemsToKeepCounts;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        sortingBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
        font = new BitmapFont();
        UniversalBinFactory binFactory = new UniversalBinFactory();


        // Spawn the collected items
        itemManager.spawnCollectedItems(itemManager.getItemScores());
//        Array<Item> items = itemManager.getCollectedItems(); // Assuming you have a getter for the collected items
        Array<Bin> bins = new Array<Bin>();
        // Instantiate and add the bins to the array
        bins.add(binFactory.createBin(100, 200, ItemCategory.DONATION));
        bins.add(binFactory.createBin(300, 200, ItemCategory.E_WASTE));
        bins.add(binFactory.createBin(500, 200, ItemCategory.NON_RECYCLABLE));
        bins.add(binFactory.createBin(700, 200, ItemCategory.RECYCLABLE));


//        sortingManager = new SortingManager(items, bins, stage, batch);
        Gdx.input.setInputProcessor(sortingManager);
    }
    

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLUE);
        batch.begin();
        batch.draw(sortingBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        
        // Render the collected items
        itemManager.render(batch);

        batch.end();
//        sortingManager.render(); // Add this line after batch.end()
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void dispose() {
        sortingBg.dispose();
        batch.dispose();
        font.dispose();
    }
}
