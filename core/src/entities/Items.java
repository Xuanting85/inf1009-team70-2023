package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;

import collision.Collidable;
import collision.NonCollidable;
import screens.AudioManager;

public class Items extends Collidable {

	private TextureRegion[] textures;
	private float[] xPositions, yPositions, speeds;
	private float screenHeight, timer;
	private int currentItemIndex;
	private int secondItemIndex;
	private int thirdItemIndex;
	private SpriteBatch batch;
	private int collisionCount;
	private static int[] itemScores = new int[24];
	private AudioManager audioManager = AudioManager.getInstance();
	


	public Items(float x, float y, float width, float height) {
		super(x, y, width, height);
		setTextures(new TextureRegion[24]);
		// Donations
		getTextures()[0] = new TextureRegion(new Texture("collectables/donations/clothes.png"));
		getTextures()[1] = new TextureRegion(new Texture("collectables/donations/stationery.png"));
		getTextures()[2] = new TextureRegion(new Texture("collectables/donations/toys.png"));

		// e-Waste
		getTextures()[3] = new TextureRegion(new Texture("collectables/eWaste/keyboard.png"));
		getTextures()[4] = new TextureRegion(new Texture("collectables/eWaste/lightBulb.png"));
		getTextures()[5] = new TextureRegion(new Texture("collectables/eWaste/mobile.png"));

		// Non-Recyclables
		getTextures()[6] = new TextureRegion(new Texture("collectables/nonRecyclables/bananaSkin.png"));
		getTextures()[7] = new TextureRegion(new Texture("collectables/nonRecyclables/cassette.png"));
		getTextures()[8] = new TextureRegion(new Texture("collectables/nonRecyclables/orangeSkin.png"));
		getTextures()[9] = new TextureRegion(new Texture("collectables/nonRecyclables/paperDisposables.png"));
		getTextures()[10] = new TextureRegion(new Texture("collectables/nonRecyclables/plasticCrockery.png"));
		getTextures()[11] = new TextureRegion(new Texture("collectables/nonRecyclables/stainedFoodContainer.png"));
		getTextures()[12] = new TextureRegion(new Texture("collectables/nonRecyclables/styrofoam.png"));
		getTextures()[13] = new TextureRegion(new Texture("collectables/nonRecyclables/woodenChopsticks.png"));

		// Recyclables
		getTextures()[14] = new TextureRegion(new Texture("collectables/recyclables/cardbox.png"));
		getTextures()[15] = new TextureRegion(new Texture("collectables/recyclables/cd.png"));
		getTextures()[16] = new TextureRegion(new Texture("collectables/recyclables/drinkCarton.png"));
		getTextures()[17] = new TextureRegion(new Texture("collectables/recyclables/glassBottle.png"));
		getTextures()[18] = new TextureRegion(new Texture("collectables/recyclables/metalTin.png"));
		getTextures()[19] = new TextureRegion(new Texture("collectables/recyclables/newspaper.png"));
		getTextures()[20] = new TextureRegion(new Texture("collectables/recyclables/paintCan.png"));
		getTextures()[21] = new TextureRegion(new Texture("collectables/recyclables/paper.png"));
		getTextures()[22] = new TextureRegion(new Texture("collectables/recyclables/plasticBottle.png"));
		getTextures()[23] = new TextureRegion(new Texture("collectables/recyclables/ziplockBag.png"));

		setxPositions(new float[getTextures().length]);
		setyPositions(new float[getTextures().length]);
		speeds = new float[getTextures().length];
		screenHeight = Gdx.graphics.getHeight();
		timer = 0;
		currentItemIndex = MathUtils.random(getTextures().length - 1);
		secondItemIndex = MathUtils.random(getTextures().length - 1);
		thirdItemIndex = MathUtils.random(getTextures().length - 1);
		batch = new SpriteBatch();

		// Initialize the x, y positions and speeds of each texture
		for (int i = 0; i < getTextures().length; i++) {
			getxPositions()[i] = MathUtils.random(0, Gdx.graphics.getWidth() - getTextures()[i].getRegionWidth());
			getyPositions()[i] = MathUtils.random(-screenHeight, -getTextures()[i].getRegionHeight());
			speeds[i] = MathUtils.random(100, 200);
		}
	}
	
	// This item is a placeholder for the draggable items for sorting screen,
	// since the sorting screen items shouldn't follow the same logic as the first screen
	// where there is a player object taken as parameters
	// and the items move in a preset pattern downwards towards the bottom of the screen
	// for sorting, we want the item to spawn in a preset position and be dragged
	// towards the corresponding baskets, where if the hitboxes overlap,
	// the item is hidden and a new score is incremented
	public Items(TextureRegion texture, float x, float y) {
	    super(x, y, texture.getRegionWidth(), texture.getRegionHeight());
	    setTextures(new TextureRegion[] {texture});
	    setxPositions(new float[] {x});
	    setyPositions(new float[] {y});
	    speeds = new float[] {0};
	    screenHeight = Gdx.graphics.getHeight();
	    timer = 0;
	    currentItemIndex = 0;
	    batch = new SpriteBatch();
	}

	
	// my attempt at making drag and drop controls, however its still really wonky, the
	// invisible shape can be dragged around somewhat by spam clicking, but the texture doesn't
	// move, you can check this by looking at the console and spam clicking on the item.
	public void handleInput(float touchX, float touchY) {
	    // Only handle input for the current item
	    Collidable currentItem = new Collidable(getxPositions()[currentItemIndex], getyPositions()[currentItemIndex],
	            getTextures()[currentItemIndex].getRegionWidth(), getTextures()[currentItemIndex].getRegionHeight());

	    // Check if the player touched the item
	    if (currentItem.contains(touchX, touchY)) {
			System.out.println("Player touched item");
	        // Set the item position to the touch position
	        getxPositions()[currentItemIndex] = touchX - getTextures()[currentItemIndex].getRegionWidth() / 2f;
	        getyPositions()[currentItemIndex] = touchY - getTextures()[currentItemIndex].getRegionHeight() / 2f;
	        
	        // Draw hitbox
	        ShapeRenderer shapeRenderer = new ShapeRenderer();
	        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
	        shapeRenderer.rect(currentItem.getX(), currentItem.getY(), currentItem.getWidth(), currentItem.getHeight());
	        shapeRenderer.end();
	       
	    }
	}

	public TextureRegion[] getTextures() {
		return textures;
	}

	public void setTextures(TextureRegion[] textures) {
		this.textures = textures;
	}

	public float[] getxPositions() {
		return xPositions;
	}

	public void setxPositions(float[] xPositions) {
		this.xPositions = xPositions;
	}

	public float[] getyPositions() {
		return yPositions;
	}

	public void setyPositions(float[] yPositions) {
		this.yPositions = yPositions;
	}
	
	public int[] getItemScores() {
	    return itemScores;
	}
	
	
	public void render(float delta, Player player) {
		batch.begin();
		timer += delta;

		// Update the current item
		getyPositions()[currentItemIndex] -= speeds[currentItemIndex] * delta;
		batch.draw(getTextures()[currentItemIndex].getTexture(), getxPositions()[currentItemIndex],
	            getyPositions()[currentItemIndex]);

		getyPositions()[secondItemIndex] -= speeds[secondItemIndex] * delta;
		batch.draw(getTextures()[secondItemIndex].getTexture(), getxPositions()[secondItemIndex],
				getyPositions()[secondItemIndex]);

		getyPositions()[thirdItemIndex] -= speeds[thirdItemIndex] * delta;
		batch.draw(getTextures()[thirdItemIndex].getTexture(), getxPositions()[thirdItemIndex],
				getyPositions()[thirdItemIndex]);

		// Check for collision with player
		Collidable playerObject = new Collidable(player.getX(), player.getY(), player.getWidth(), player.getHeight());
		Collidable currentItem = new Collidable(getxPositions()[currentItemIndex], getyPositions()[currentItemIndex],
		            getTextures()[currentItemIndex].getRegionWidth(), getTextures()[currentItemIndex].getRegionHeight());
		Collidable secondItem = new Collidable(getxPositions()[secondItemIndex], getyPositions()[secondItemIndex],
				getTextures()[secondItemIndex].getRegionWidth(), getTextures()[secondItemIndex].getRegionHeight());
		Collidable thirdItem = new Collidable(getxPositions()[thirdItemIndex], getyPositions()[thirdItemIndex],
				getTextures()[thirdItemIndex].getRegionWidth(), getTextures()[thirdItemIndex].getRegionHeight());
		if (playerObject.collideWith(currentItem)) {
			System.out.println("Boom");
			audioManager.playEffect();
		    // Increment the collision count
		    itemScores[currentItemIndex]++;
			
			// Hide the item
			getyPositions()[currentItemIndex] = screenHeight + getTextures()[currentItemIndex].getRegionHeight();

			// Drop a new item
			currentItemIndex = MathUtils.random(getTextures().length - 1);
			getyPositions()[currentItemIndex] = MathUtils.random(screenHeight, 2 * screenHeight);
			speeds[currentItemIndex] = MathUtils.random(100, 200);
		} else if (playerObject.collideWith(secondItem)) {
			System.out.println("Boom");
			audioManager.playEffect();
			// Increment the collision count
			itemScores[secondItemIndex]++;

			// Hide the item
			getyPositions()[secondItemIndex] = screenHeight + getTextures()[secondItemIndex].getRegionHeight();

			// Drop a new item
			secondItemIndex = MathUtils.random(getTextures().length - 1);
			getyPositions()[secondItemIndex] = MathUtils.random(screenHeight, 2 * screenHeight);
			speeds[secondItemIndex] = MathUtils.random(100, 150);
		} else if (playerObject.collideWith(thirdItem)) {
			System.out.println("Boom");
			audioManager.playEffect();
			// Increment the collision count
			itemScores[thirdItemIndex]++;

			// Hide the item
			getyPositions()[thirdItemIndex] = screenHeight + getTextures()[thirdItemIndex].getRegionHeight();

			// Drop a new item
			thirdItemIndex = MathUtils.random(getTextures().length - 1);
			getyPositions()[thirdItemIndex] = MathUtils.random(screenHeight, 2 * screenHeight);
			speeds[thirdItemIndex] = MathUtils.random(50, 150);
		}

		// If the current item goes off the bottom of the screen, drop a new item
		if (getyPositions()[currentItemIndex] < -getTextures()[currentItemIndex].getRegionHeight()) {
			currentItemIndex = MathUtils.random(getTextures().length - 1);
			getyPositions()[currentItemIndex] = MathUtils.random(screenHeight, 2 * screenHeight);
			speeds[currentItemIndex] = MathUtils.random(100, 200);
		} else if (getyPositions()[secondItemIndex] < -getTextures()[secondItemIndex].getRegionHeight()) {
			secondItemIndex = MathUtils.random(getTextures().length - 1);
			getyPositions()[secondItemIndex] = MathUtils.random(screenHeight, 2 * screenHeight);
			speeds[secondItemIndex] = MathUtils.random(100, 150);
		} else if (getyPositions()[thirdItemIndex] < -getTextures()[thirdItemIndex].getRegionHeight()) {
			thirdItemIndex = MathUtils.random(getTextures().length - 1);
			getyPositions()[thirdItemIndex] = MathUtils.random(screenHeight, 2 * screenHeight);
			speeds[thirdItemIndex] = MathUtils.random(50, 150);
		}

		batch.end();
	}
}
