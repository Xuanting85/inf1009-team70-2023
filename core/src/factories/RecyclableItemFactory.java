package factories;

import com.badlogic.gdx.math.MathUtils;

import entities.RecyclableItem;
import entities.Bin;
import entities.DonationItem;
import entities.Item;
import entities.ItemCategory;
import entities.ItemType;

public class RecyclableItemFactory implements ItemFactory, BinFactory {
    public Item createItem(float x, float y, ItemType itemType) {
        ItemType[] donationItems = ItemType.getRecyclableItems();
        int randomIndex = MathUtils.random(donationItems.length - 1);
        itemType = donationItems[randomIndex];
        return new DonationItem(x, y, itemType);
    }
    @Override
    public Bin createBin(float x, float y, ItemCategory category) {
        float width = 100; // Set the bin width
        float height = 100; // Set the bin height
        return new Bin(x, y, category, width, height);
    }
}
