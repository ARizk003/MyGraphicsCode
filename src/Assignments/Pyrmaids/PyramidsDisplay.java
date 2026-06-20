package Assignments.Pyrmaids;

import Assignments.DrawingUtilities.PrimitiveShapes;
import Assignments.Village.Tree;

import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLEventListener;

public class PyramidsDisplay implements GLEventListener {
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

        brush.drawGrid(gl, 800, 450);

        brush.setHexColor(gl, "#FFFF00");
        brush.setCenter(-200.f, 0.0f);
        brush.drawEquiTriangle(200.0f);

        gl.glPushMatrix();
        gl.glScaled(0.8f, 0.8f, 1.0);
        gl.glTranslated(100.0, 10.0, 0.0);
        brush.drawEquiTriangle(200.0f);
        gl.glPopMatrix();

        gl.glPushMatrix();
        gl.glScaled(0.6f, 0.6f, 1.0);
        gl.glTranslated(200.0, 20.0, 0.0);
        brush.drawEquiTriangle(200.0f);
        gl.glPopMatrix();

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(0.0f, 160.f);
        brush.drawDisc(50.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(-50.0f, 150.f);
        brush.drawDisc(50.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(50.0f, 150.f);
        brush.drawDisc(50.0f);
////////////////////////////////////////////////////
        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(20.0f, 130.0f);
        brush.drawDisc(35.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(-100.0f, 130.0f);
        brush.drawDisc(35.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(-60.0f, 130.0f);
        brush.drawDisc(35.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(-20.0f, 130.f);
        brush.drawDisc(35.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(60.0f, 130.0f);
        brush.drawDisc(35.0f);

        brush.setHexColor(gl, "#FFFFFF");
        brush.setCenter(100.0f, 130.0f);
        brush.drawDisc(35.0f);

        Tree tree = new Tree(gl);
        gl.glPushMatrix();
        gl.glScaled(0.6 ,0.6 , 1.0);
        tree.drawTreeType3(-550.0f, -150.0f, 30.0f, 160.0f);
        gl.glPopMatrix();


        gl.glPushMatrix();
        gl.glScaled(0.3 ,0.3 ,1.0);
        tree.drawTreeType3(+325.0f, -50.0f, 30.0f, 160.0f);
        gl.glPopMatrix();


    }

    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int i, int i1, int i2, int i3) {

    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean b, boolean b1) {

    }
}
