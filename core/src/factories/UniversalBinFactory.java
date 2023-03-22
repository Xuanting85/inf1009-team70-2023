package factories;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

import entities.Bin;
import entities.ItemCategory;

public class UniversalBinFactory implements BinFactory {
    private Texture donationBinTexture;
    private Texture eWasteBinTexture;
    private Texture nonRecyclableBinTexture;
    private Texture recyclableBinTexture;

    public UniversalBinFactory() {
        donationBinTexture = new Texture(Gdx.files.internal("images/ground/donationbin.png"));
        eWasteBinTexture = new Texture(Gdx.files.internal("images/ground/ewastebin.png"));
        nonRecyclableBinTexture = new Texture(Gdx.files.internal("images/ground/nonrecyclablebin.png"));
        recyclableBinTexture = new Texture(Gdx.files.internal("images/ground/recyclablebin.png"));
    }

    @Override
    public Bin createBin(float x, float y, ItemCategory category) {
        float width = 100; // Set the bin width
        float height = 100; // Set the bin height
        Texture binTexture;

        switch (category) {
            case DONATION:
                binTexture = donationBinTexture;
                break;
            case E_WASTE:
                binTexture = eWasteBinTexture;
                break;
            case NON_RECYCLABLE:
                binTexture = nonRecyclableBinTexture;
                break;
            case RECYCLABLE:
                binTexture = recyclableBinTexture;
                break;
            default:
                throw new IllegalArgumentException("Unsupported category: " + category);
        }

        return new Bin(x, y, category, width, height, binTexture);
    }
}

