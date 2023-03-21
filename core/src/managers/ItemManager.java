package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import entities.*;
import screens.AudioManager;
import factories.*;

import java.util.ArrayList;
import java.util.List;

public class ItemManager {
    private List<Item> items;
    private Player player;
    private int[] itemScores;
    private AudioManager audioManager = AudioManager.getInstance();

    // Factories
    private DonationItemFactory donationItemFactory;
    private EWasteItemFactory eWasteItemFactory;
    private NonRecyclableItemFactory nonRecyclableItemFactory;
    private RecyclableItemFactory recyclableItemFactory;

    public ItemManager(Player player) {
        this.player = player;
        this.items = new ArrayList<>();
        this.itemScores = new int[24]; // assuming 24 different item types

        // Initialize factories
        donationItemFactory = new DonationItemFactory();
        eWasteItemFactory = new EWasteItemFactory();
        nonRecyclableItemFactory = new NonRecyclableItemFactory();
        recyclableItemFactory = new RecyclableItemFactory();
        
        // Spawn initial items
        int initialItemCount = 5;
        for (int i = 0; i < initialItemCount; i++) {
            spawnItem();
        }
    
    }

    public void update(float delta) {
        // Update items and check for collision
        for (Item item : items) {
            if (item instanceof Collidable) {
                Collidable collidableItem = (Collidable) item;
                item.update(delta);

                if (collidableItem.checkCollision(player) || item.getY() + item.getHeight() < 0) {
                    System.out.println("Boom");
                    audioManager.playEffect();
                    itemScores[item.getItemType().ordinal()]++;
                    respawnItem(item);
                    
                
                }
            }
        }
    }

    public void render(SpriteBatch batch) {
        for (Item item : items) {
            item.render(batch);
        }
    }

    public void spawnItem() {
        ItemType itemType = ItemType.values()[MathUtils.random(ItemType.values().length - 1)];
        float x = MathUtils.random(0, player.getWidth() - itemType.getWidth());
        float y = MathUtils.random(Gdx.graphics.getHeight(), 2 * Gdx.graphics.getHeight());


        switch (itemType.getCategory()) {
            case DONATION:
                items.add(donationItemFactory.createItem(x, y, itemType));
                break;
            case E_WASTE:
                items.add(eWasteItemFactory.createItem(x, y, itemType));
                break;
            case NON_RECYCLABLE:
                items.add(nonRecyclableItemFactory.createItem(x, y, itemType));
                break;
            case RECYCLABLE:
                items.add(recyclableItemFactory.createItem(x, y, itemType));
                break;
        }
    }

    private void respawnItem(Item item) {
        ItemType itemType = ItemType.values()[MathUtils.random(ItemType.values().length - 1)];
        item.setItemType(itemType); // Set the item type first
        item.setX(MathUtils.random(0, player.getWidth() - itemType.getWidth()));
        item.setY(MathUtils.random(player.getHeight(), 2 * player.getHeight()));
        item.setSpeed(MathUtils.random(100, 200));
        item.setTextureRegion(new TextureRegion(itemType.getTexture()));
    }



    public int[] getItemScores() {
        return itemScores;
    }
}
