package collision;

public interface iCollidable {

	public boolean collidesWith(Collidable other);

	public void handleCollision(Collidable entity, Collidable otherEntity);

}
