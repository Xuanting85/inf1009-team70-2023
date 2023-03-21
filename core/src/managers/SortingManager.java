package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import entities.Item;
import java.util.ArrayList;
import java.util.List;

public class SortingManager extends InputAdapter {
    private List<Item> items;
    private Item selectedItem;
    private Stage stage;
    private Image donationBin;
    private Image eWasteBin;
    private Image nonRecyclableBin;
    private Image recyclableBin;
    private Vector2 touchOffset;

    public SortingManager(List<Item> items, Stage stage) {
        this.items = items;
        this.stage = stage;
        this.touchOffset = new Vector2();

        // Initialize bins
        initBins();
    }

    private void initBins() {
        // Create your Image objects for the bins and add them to the stage
        // Set their positions and sizes as required
        // Make sure to import the textures for the bins

        // Example:
        // donationBin = new Image(texture);
        // donationBin.setPosition(x, y);
        // donationBin.setSize(width, height);
        // stage.addActor(donationBin);
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        Vector2 touchPos = stage.screenToStageCoordinates(new Vector2(screenX, screenY));
        for (Item item : items) {
            if (item.getBoundingRectangle().contains(touchPos)) {
                selectedItem = item;
                touchOffset.set(touchPos.x - item.getX(), touchPos.y - item.getY());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        if (selectedItem != null) {
            Vector2 touchPos = stage.screenToStageCoordinates(new Vector2(screenX, screenY));
            selectedItem.setPosition(touchPos.x - touchOffset.x, touchPos.y - touchOffset.y);
        }
        return selectedItem != null;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        if (selectedItem != null) {
            Vector2 touchPos = stage.screenToStageCoordinates(new Vector2(screenX, screenY));
            checkCollisionWithBins();
            selectedItem = null;
            return true;
        }
        return false;
    }

    private void checkCollisionWithBins() {
        if (selectedItem.getBoundingRectangle().overlaps(donationBin.getBoundingRectangle()) &&
            selectedItem.getItemType().getCategory() == ItemCategory.DONATION) {
            System.out.println("Boom");
            items.remove(selectedItem);
        } else if (selectedItem.getBoundingRectangle().overlaps(eWasteBin.getBoundingRectangle()) &&
            selectedItem.getItemType().getCategory() == ItemCategory.E_WASTE) {
            System.out.println("Boom");
            items.remove(selectedItem);
        } else if (selectedItem.getBoundingRectangle().overlaps(nonRecyclableBin.getBoundingRectangle()) &&
            selectedItem.getItemType().getCategory() == ItemCategory.NON_RECYCLABLE) {
            System.out.println("Boom");
            items.remove(selectedItem);
        } else if (selectedItem.getBoundingRectangle().overlaps(recyclableBin.getBoundingRectangle()) &&
            selectedItem.getItemType().getCategory() == ItemCategory.RECYCLABLE) {
            System.out.println("Boom");
            items.remove(selectedItem);
        }
    }
}


public class SortingManager {
    private Array<Item> items;
    private Array<Bin> bins;
    private Stage stage;

    public SortingManager(Array<Item> items, Stage stage) {
        this.items = items;
        this.bins = new Array<>();
        this.stage = stage;

        createBins();
    }

    private void createBins() {
        // Create a bin for each category
        BinFactory donationBinFactory = new DonationBinFactory();
        Bin donationBin = donationBinFactory.createBin(/* x */, /* y */, ItemCategory.DONATION);
        stage.addActor(donationBin);
        bins.add(donationBin);

        // Add similar code for E_Waste, NonRecyclable, and Recyclable
    }

    // Add methods for dragging items and checking collision with bins
}