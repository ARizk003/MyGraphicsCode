package Assignments.Village;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;

public class Tree extends PrimitiveShapes {
    public Tree(GL gl) {
        super(gl);
    }

    public void drawTreeType1(float x0, float y0, float width, float length) {


//        setCenter(x0, y0 + length);
//        setHexColor(getGL(), "#369411");
//        drawClosedCurve(width/2.0f);
//        setCenter(x0, y0);
//
//        setCenter(x0 + width / 2.0f, y0 + length / 2.0f);
//        setHexColor(getGL(), "#369411");
//        drawClosedCurve(width/2.0f);
//        setCenter(x0, y0);
//
//        setCenter(x0 - width / 2.0f, y0 + length / 2.0f);
//        setHexColor(getGL(), "#369411");
//        drawClosedCurve(width/2.0f);
//        setCenter(x0, y0);

        setCenter(x0, y0);
        setHexColor(getGL(), "x94583D");
        drawIsoTriangle(width, length);
        setHexColor(gl, "#B5E61D");
        setCenter(x0, y0 + (2 * length) / 3);
        drawOval(10.f, 20.0f);

//        setHexColor(gl, "#B5E61D");
//        setCenter(x0, y0 + (2 * length) / 3);



    }

    public void drawTreeType2(float x0, float y0, float width, float length) {


        setCenter(x0, y0);
        setHexColor(gl, "x94583D");
        drawIsoTriangle(width, length);
        setHexColor(gl, "#B5E61D");
        setCenter(x0, y0 + (2 * length) / 3 + 50.0f);
        drawOval(width * 1.5f, length * 0.3f);

        setCenter(x0 - 30.0f, y0 + (2 * length) / 3 - 20.0f);
        drawOval(width * 1.5f, length * 0.18f);

        setCenter(x0 + 30.0f, y0 + (2 * length) / 3 + 20.0f);
        drawOval(width * 1.5f, length * 0.3f);

        setCenter(x0 + 30.0f, y0 + (2 * length) / 3 - 20.0f);
        drawOval(width * 1.5f, length * 0.3f);

        setCenter(x0 - 30.0f, y0 + (2 * length) / 3 + 20.0f);
        drawDisc( length * 0.3f);




    }
    public void drawTreeType3(float x0, float y0, float width, float length) {


        setCenter(x0, y0);
        setHexColor(gl, "x94583D");
        drawIsoTriangle(width, length);
        setHexColor(gl, "#1B8A15");
        setCenter(x0, y0 + (2 * length) / 3 + 50.0f);
        drawOval(width * 1.5f, length * 0.3f);

        setCenter(x0 - 30.0f, y0 + (2 * length) / 3 - 20.0f);
        drawOval(width * 1.5f, length * 0.18f);

        setCenter(x0 + 30.0f, y0 + (2 * length) / 3 + 20.0f);
        drawOval(width * 1.5f, length * 0.3f);

        setCenter(x0 + 30.0f, y0 + (2 * length) / 3 - 20.0f);
        drawOval(width * 1.5f, length * 0.3f);

        setCenter(x0 - 30.0f, y0 + (2 * length) / 3 + 20.0f);
        drawDisc( length * 0.3f);




    }
}
