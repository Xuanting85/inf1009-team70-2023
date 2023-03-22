package factories;

import com.badlogic.gdx.math.MathUtils;

import entities.NonRecyclableItem;
import entities.Bin;
import entities.DonationItem;
import entities.Item;
import entities.ItemCategory;
import entities.ItemType;

public class NonRecyclableItemFactory implements ItemFactory {
    public Item createItem(float x, float y, ItemType itemType) {
        ItemType[] donationItems = ItemType.getNonRecyclableItems();
        int randomIndex = MathUtils.random(donationItems.length - 1);
        itemType = donationItems[randomIndex];
        return new DonationItem(x, y, itemType);
    }

}
