package Assignments.Village;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;

public class Road extends PrimitiveShapes {
    public Road(GL gl) {
        super(gl);
    }

    public void drawRoad(float[] center, float width, float height) {
        setColor(0.0f, 0.0f, 0.0f);
        setCenter(center[0], center[1]);
        drawRectangle(width, height);
    }

    public void drawRoad(float cenetrX, float centerY, float width, float height) {
        setColor(0.0f, 0.0f, 0.0f);
        setCenter(cenetrX, centerY);
        drawRectangle(width, height);

    }
}
