package com.mygdx.game;

public class CollisionDetector {

	public static boolean collisionCheck(float playerX, float playerY, float playerHeight, float playerWidth, float rectX,
			float rectY, float rectWidth, float rectHeight) {
		float closestX = clamp(playerX, rectX, rectX + rectWidth);
		float closestY = clamp(playerY, rectY, rectY + rectHeight);

		float distanceX = playerX - closestX;
		float distanceY = playerY - closestY;

		float distanceSquared = distanceX * distanceX + distanceY * distanceY;
		return distanceSquared < playerHeight * playerWidth;
	}

	private static float clamp(float value, float min, float max) {
		return Math.max(min, Math.min(value, max));
	}

}
