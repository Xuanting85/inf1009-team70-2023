package com.team70.game;

public class CollisionDetector {

	public static boolean isCircleRectCollision(float circleX, float circleY, float circleRadius, float rectX,
			float rectY, float rectWidth, float rectHeight) {
		float closestX = clamp(circleX, rectX, rectX + rectWidth);
		float closestY = clamp(circleY, rectY, rectY + rectHeight);

		float distanceX = circleX - closestX;
		float distanceY = circleY - closestY;

		float distanceSquared = distanceX * distanceX + distanceY * distanceY;
		return distanceSquared < circleRadius * circleRadius;
	}

	private static float clamp(float value, float min, float max) {
		return Math.max(min, Math.min(value, max));
	}

}
