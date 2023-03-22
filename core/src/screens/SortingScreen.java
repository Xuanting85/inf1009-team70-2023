package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.utils.DragAndDrop;
import com.team70.game.BaseClass;

import entities.BaseItem;
import entities.Item;
import managers.ItemManager;
import managers.SortingManager;

public class SortingScreen extends ScreenAdapter {

    private BaseClass game;
    private SpriteBatch batch;
    private Texture bgTexture;
    private SortingManager sortingManager;
    private Stage stage;
    private DragAndDrop dragAndDrop;


    public SortingScreen(BaseClass game, ItemManager itemManager) {
        this.game = game;
        batch = new SpriteBatch();
        bgTexture = new Texture(Gdx.files.internal("images/gameBackground.png"));
        sortingManager = new SortingManager(game, itemManager); // Pass itemManager instance
        itemManager.spawnCollectedItems(itemManager.getItemScores());

        stage = new Stage();
        Gdx.input.setInputProcessor(stage);

        dragAndDrop = new DragAndDrop();
        for (final Item item  : itemManager.getCollectedItems()){
            BaseItem baseItem = item.getItemType();
            if(baseItem.isDraggable()){
                // Create an actor for the item and add it to the stage
                final Actor actor = new Actor();
                actor.setBounds(item.getX(), item.getY(), item.getWidth(), item.getHeight());
                actor.setTouchable(Touchable.enabled);
                actor.addListener(new InputListener(){
                    @Override
                    public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                        dragAndDrop.setDragActorPosition(x, y);
                        dragAndDrop.setActive(true);
                        dragAndDrop.startDrag(new DragAndDrop.Payload(), event.getListenerActor());
                        return true;
                    }
                });
                stage.addActor(actor);

                dragAndDrop.addSource(new DragAndDrop.Source(actor){
                    @Override
                    public DragAndDrop.Payload dragStart(InputEvent event, float x, float y, int pointer) {
                        DragAndDrop.Payload payload = new DragAndDrop.Payload();
                        payload.setObject(item);
                        // add the item's image to the drag payload
                        payload.setDragActor(item.getTextureRegion());
                        return payload;
                    }
                });

                // make the item droppable
                dragAndDrop.addTarget(new DragAndDrop.Target(actor) {
                    @Override
                    public boolean drag(DragAndDrop.Source source, DragAndDrop.Payload payload, float x, float y, int pointer) {
                        return true;
                    }

                    @Override
                    public void drop(DragAndDrop.Source source, DragAndDrop.Payload payload, float x, float y, int pointer) {
                        // handle the drop event here
                    }
                });
            }
        }

    }

    @Override
    public void render(float delta) {
        batch.begin();
        batch.draw(bgTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        sortingManager.render(batch);
        stage.act(delta);
        stage.draw();
        batch.end();
    }

    @Override
    public void dispose() {
        stage.dispose();
        dragAndDrop.clear();
        dragAndDrop = null;
        batch.dispose();
        bgTexture.dispose();
    }
}
