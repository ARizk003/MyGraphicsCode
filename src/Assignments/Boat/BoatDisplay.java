package Assignments.Boat;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLEventListener;

public class BoatDisplay implements GLEventListener {

    float move = 0;
    float move2 = 0;

    float step = 1.0f;//1 deg

    float zoomInScale = 1.0f;
    float zoomOutScale = 1.0f;

    float zoomCoeff = 1;
    private String whatToDraw = "";
    private String changeStep = "";


    public String getWhatToDraw() {

        return whatToDraw;
    }

    public void setWhatToDraw(String whatToDraw) {

        this.whatToDraw = whatToDraw;
    }

    public String getChangeStep() {

        return changeStep;
    }

    public void setChangeStep(String changeStep) {

        this.changeStep = changeStep;
    }

    public float getStep() {
        return step;
    }

    public void setStep(float step) {
        this.step = step;
    }


    @Override
    public void init(GLAutoDrawable glAutoDrawable) {
        GL gl = glAutoDrawable.getGL();

        gl.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        gl.glMatrixMode(GL.GL_PROJECTION);
        gl.glLoadIdentity();

        gl.glOrtho(-400, 400, -225, 225, -1, 1);

    }

    @Override
    public void display(GLAutoDrawable glAutoDrawable) {
        GL gl = glAutoDrawable.getGL();
        PrimitiveShapes brush = new PrimitiveShapes(gl);
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);


        brush.setHexColor(gl, "#10C6FF");
        brush.setCenter(0.0f, 0.0f);

        brush.drawRectangle(800.0f, 450.0f);


        brush.setHexColor(gl, "xFFFFFF");


        switch (whatToDraw) {
            case "":
                defaultBoat(brush, gl, move);
                break;
            case "moveLeftPalnets":
                move2 = move;
//                move = move + step;
                move = move + step / ((float) Math.PI);
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                glMoveBoatRight(brush, gl, +move);
                gl.glPopMatrix();
                break;
            case "moveRightPlanets":
                move2 = move;
//                move = move + step;
                move -= step / ((float) Math.PI);
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                glMoveBoatLeft(brush, gl, -move);
                gl.glPopMatrix();
                break;

            case "zoomIn":

                zoomCoeff *= 1.1f;
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                if (move - move2 < 0)
                    glMoveBoatRight(brush, gl, move);
                else glMoveBoatLeft(brush, gl, move);
                gl.glPopMatrix();
                break;
            case "zoomOut":

                zoomCoeff /= 1.1f;
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                if (move - move2 < 0)
                    glMoveBoatRight(brush, gl, move);
                else glMoveBoatLeft(brush, gl, move);
                gl.glPopMatrix();

                break;
            default:
                whatToDraw = "x";


        }
    }

    private void glMoveBoatRight(PrimitiveShapes brush, GL gl, float move) {


        gl.glPushMatrix();
        gl.glTranslated(-move, 0, 0);


        brush.setCenter(0.0f, 10.0f);
        brush.setHexColor(gl,"#8C5C42");
        brush.drawRectangle(10.0f, 30.0f);
        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(0.0f, 0.0f);
        brush.drawTrapiezium(60.0f, 20.f, 15.0f);

        gl.glPopMatrix();
    }

    private void defaultBoat(PrimitiveShapes brush, GL gl, float move) {




        brush.setCenter(0.0f, 10.0f);
        brush.setHexColor(gl,"#8C5C42");
        brush.drawRectangle(10.0f, 30.0f);
        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(0.0f, 0.0f);

        brush.drawTrapiezium(60.0f, 20.f, 15.0f);

    }

    private void glMoveBoatLeft(PrimitiveShapes brush, GL gl, float move) {



        gl.glPushMatrix();
        gl.glTranslated(move, 0, 0);


        brush.setCenter(0.0f, 10.0f);
        brush.setHexColor(gl,"#8C5C42");
        brush.drawRectangle(10.0f, 30.0f);
        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(0.0f, 0.0f);
        brush.drawTrapiezium(60.0f, 20.f, 15.0f);
        brush.setCenter(0.0f,5.0f);
        brush.leftAngledTriangle(5.0f,10.0f);

        gl.glPopMatrix();
    }


    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int i, int i1, int i2, int i3) {

    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean b, boolean b1) {

    }
}
