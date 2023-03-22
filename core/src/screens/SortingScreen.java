package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.team70.game.BaseClass;
import entities.Bin;
import entities.ItemCategory;
import entities.ItemType;
import factories.BinFactory;
import factories.DonationItemFactory;
import factories.EWasteItemFactory;
import factories.NonRecyclableItemFactory;
import factories.RecyclableItemFactory;
import factories.UniversalBinFactory;

public class SortingScreen extends ScreenAdapter {

    private BaseClass game;
    private SpriteBatch batch;
    private Texture bgTexture;
    private Bin[] bins;

    public SortingScreen(BaseClass game) {
        this.game = game;
        batch = new SpriteBatch();
        bgTexture = new Texture(Gdx.files.internal("images/gameBackground.png"));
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

    @Override
    public void render(float delta) {
        batch.begin();
        batch.draw(bgTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        for (Bin bin : bins) {
            TextureRegion binTextureRegion = new TextureRegion(bin.getTexture());
            float x = bin.getX() - bin.getWidth() / 2;
            float y = bin.getY() - bin.getHeight() / 2;
            batch.draw(binTextureRegion, x, y, bin.getWidth(), bin.getHeight());
        }

        batch.end();
    }



    @Override
    public void dispose() {
        batch.dispose();
        bgTexture.dispose();
    }
}
