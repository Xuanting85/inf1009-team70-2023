package factories;

import entities.Item;
import entities.ItemType;

public abstract interface ItemFactory {
	Item createItem(float x, float y, ItemType itemType);
}