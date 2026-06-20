package Assignments.Village;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLEventListener;

public class VillageDisplay implements GLEventListener {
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

        brush.setCenter(0.0f, 0.0f);
        brush.setHexColor(gl, "#52CAFF");
        brush.drawRectangle(800, 450);
        brush.setCenter(0.0f, -130f);
        brush.setHexColor(gl, "#92FF41");
        brush.drawRectangle(800, 225);

        float sunRadius = 30.0f;
        brush.setHexColor(gl, "#FFFF00");
        brush.setCenter(400 - sunRadius - 20, 225 - sunRadius - 20);
        brush.drawDisc(sunRadius);


        Tree tree1 = new Tree(gl);

        tree1.drawTreeType3(-310.0f, -100.0f, 30.0f, 120.0f);


        tree1.drawTreeType1(-15.0f, -15.0f, 10.0f, 60.0f);

        gl.glPushMatrix();
        gl.glScaled(0.8, 0.8, 1);
        tree1.drawTreeType3(110.0f, -135.0f, 30.0f, 120.0f);
        gl.glPopMatrix();

        House house = new House(gl);
        house.setHexColor(gl, "#FF0000");
        house.drawHouse1(250.0f, -75.0f, 200.0f, 100.f);

        house.setHexColor(gl, "#8271A3");
        house.drawHouse2(-70.0f, -10.0f, 80.0f, 40.0f);

        house.setHexColor(gl, "#FFEE0F");
        house.drawHouse3(-200.0f, -150.0f, 175.0f, 95.0f);


        Human humanBrush = new Human(gl);
        gl.glPushMatrix();
        gl.glScaled(1.3, 1.3, 1);
        humanBrush.setHexColor(gl, "#0000FF");
        humanBrush.drawHuman(270.0f, -75.0f, 20.f, 10.f);
        humanBrush.setHexColor(gl, "#FF2BFA");
        humanBrush.drawHuman(230.0f, -75.0f, 20.f, 10.f);
        gl.glPopMatrix();

        gl.glPushMatrix();
        gl.glScaled(0.8, 0.8, 1);
        humanBrush.setHexColor(gl, "#0000FF");
        humanBrush.drawHuman(-40.0f, -20.0f, 20.f, 10.f);
        humanBrush.setHexColor(gl, "#FF2BFA");
        humanBrush.drawHuman(-110.0f, -20.0f, 20.f, 10.f);
        gl.glPopMatrix();

        gl.glPushMatrix();
        gl.glScaled(1.4, 1.4, 1);
        humanBrush.setHexColor(gl, "#0000FF");
        humanBrush.drawHuman(-80.0f, -130.0f, 20.f, 10.f);
        humanBrush.setHexColor(gl, "#FF2BFA");
        humanBrush.drawHuman(-250.0f, -130.0f, 20.f, 10.f);
        gl.glPopMatrix();


        brush.setCenter(-200.0f , 140 );
        brush.setHexColor(gl , "#FFFFFF");
        brush.drawOval(40.0f , 10.0f);
        brush.setCenter(-185.0f , 150 );
        brush.setHexColor(gl , "#FFFFFF");
        brush.drawOval(40.0f , 10.0f);
        brush.setCenter(-215.0f , 160 );
        brush.setHexColor(gl , "#FFFFFF");
        brush.drawOval(40.0f , 10.0f);



        brush.setCenter(200.0f , 200 );
        brush.setHexColor(gl , "#FFFFFF");
        brush.drawOval(40.0f , 10.0f);
        brush.setCenter(185.0f , 210 );
        brush.drawOval(40.0f , 10.0f);
        brush.setCenter(215.0f , 190 );
        brush.drawOval(40.0f , 10.0f);

    }

    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int i, int i1, int i2, int i3) {


    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean b, boolean b1) {

    }
}
