package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import entities.Bin;
import entities.ItemCategory;
import factories.BinFactory;
import factories.UniversalBinFactory;
import com.team70.game.BaseClass;

public class SortingManager {

    private BaseClass game;
    private Bin[] bins;
    private ItemManager itemManager;

    public SortingManager(BaseClass game, ItemManager itemManager) {
        this.game = game;
        this.itemManager = itemManager;
        initializeBins();
    }

    private void initializeBins() {
        BinFactory binFactory = new UniversalBinFactory();

        Texture[] binTextures = {
            new Texture("images/ground/donationbin.png"),
            new Texture("images/ground/ewastebin.png"),
            new Texture("images/ground/nonrecyclablebin.png"),
            new Texture("images/ground/recyclablebin.png")
        };

        ItemCategory[] categories = {
            ItemCategory.DONATION,
            ItemCategory.E_WASTE,
            ItemCategory.NON_RECYCLABLE,
            ItemCategory.RECYCLABLE
        };

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();
        float binWidth = screenWidth / (binTextures.length + 1);
        float binY = screenHeight / 2;

        // Calculate binHeight based on the aspect ratio of the bin image
        Texture sampleBinTexture = binTextures[0]; // Using the first texture as a sample
        float aspectRatio = (float) sampleBinTexture.getHeight() / (float) sampleBinTexture.getWidth();
        float binHeight = binWidth * aspectRatio;

        bins = new Bin[binTextures.length];
        for (int i = 0; i < binTextures.length; i++) {
            float binX = (i + 1) * binWidth;
            bins[i] = binFactory.createBin(binX, binY, categories[i], binWidth, binHeight, binTextures[i]);
        }
    }

    public void render(SpriteBatch batch) {
        for (Bin bin : bins) {
            TextureRegion binTextureRegion = new TextureRegion(bin.getTexture());
            float x = bin.getX() - bin.getWidth() / 2;
            float y = bin.getY() - bin.getHeight() / 2;
            batch.draw(binTextureRegion, x, y, bin.getWidth(), bin.getHeight());
        }
        itemManager.render(batch);
    }
    
    public int[] getItemCounts() {
        return itemManager.getItemScores();
    }

}
