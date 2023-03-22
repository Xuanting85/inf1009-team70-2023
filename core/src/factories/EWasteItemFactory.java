package factories;

import com.badlogic.gdx.math.MathUtils;

import entities.Bin;
import entities.DonationItem;
import entities.EWasteItem;
import entities.Item;
import entities.ItemCategory;
import entities.ItemType;

public class EWasteItemFactory implements ItemFactory{
    @Override
    public Item createItem(float x, float y, ItemType itemType) {
        ItemType[] donationItems = ItemType.getEWasteItems();
        int randomIndex = MathUtils.random(donationItems.length - 1);
        itemType = donationItems[randomIndex];
        return new DonationItem(x, y, itemType);
    }

    
}
